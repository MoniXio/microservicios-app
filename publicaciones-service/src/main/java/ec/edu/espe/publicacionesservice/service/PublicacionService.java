package ec.edu.espe.publicacionesservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.edu.espe.publicacionesservice.domain.*;
import ec.edu.espe.publicacionesservice.dto.PublicacionCreateDto;
import ec.edu.espe.publicacionesservice.dto.PublicacionUpdateDto;
import ec.edu.espe.publicacionesservice.messaging.RabbitConfig;
import ec.edu.espe.publicacionesservice.repo.ArticuloRepository;
import ec.edu.espe.publicacionesservice.repo.LibroRepository;
import ec.edu.espe.publicacionesservice.repo.OutboxEventRepository;
import ec.edu.espe.publicacionesservice.repo.PublicacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;

@Service
public class PublicacionService {

    private final PublicacionRepository publicacionRepository;
    private final ArticuloRepository articuloRepository;
    private final LibroRepository libroRepository;
    private final OutboxEventRepository outboxRepo;
    private final ObjectMapper mapper = new ObjectMapper();

    public PublicacionService(PublicacionRepository publicacionRepository,
                              ArticuloRepository articuloRepository,
                              LibroRepository libroRepository,
                              OutboxEventRepository outboxRepo) {
        this.publicacionRepository = publicacionRepository;
        this.articuloRepository = articuloRepository;
        this.libroRepository = libroRepository;
        this.outboxRepo = outboxRepo;
    }

    // ---------- CRUD básico ----------
    @Transactional
    public Publicacion crear(PublicacionCreateDto dto, String autorPrincipalId) {
        Publicacion p;
        if (dto.getTipo() == TipoPublicacion.ARTICULO) {
            Articulo a = new Articulo();
            a.setTipo(TipoPublicacion.ARTICULO);
            a.setRevistaObjetivo(dto.getRevistaObjetivo());
            a.setSeccion(dto.getSeccion());
            a.setReferenciasBibliograficas(dto.getReferenciasBibliograficas());
            p = a;
        } else if (dto.getTipo() == TipoPublicacion.LIBRO) {
            Libro l = new Libro();
            l.setTipo(TipoPublicacion.LIBRO);
            l.setIsbn(dto.getIsbn());
            l.setNumeroPaginas(dto.getNumeroPaginas());
            l.setEdicion(dto.getEdicion());
            p = l;
        } else throw new IllegalArgumentException("Tipo no soportado");

        p.setTitulo(dto.getTitulo());
        p.setResumen(dto.getResumen());
        p.setPalabrasClave(dto.getPalabrasClave());
        p.setAutorPrincipalId(autorPrincipalId);
        p.setEstado(EstadoPublicacion.BORRADOR);
        p.setVersionActual(1);
        p.setFechaCreacion(Instant.now());
        p.setFechaActualizacion(Instant.now());

        return (p instanceof Articulo) ? articuloRepository.save((Articulo) p)
                : libroRepository.save((Libro) p);
    }

    public List<Publicacion> listar() { return publicacionRepository.findAll(); }

    public Publicacion obtener(UUID id) {
        return publicacionRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Publicación no encontrada"));
    }

    @Transactional
    public Publicacion actualizar(UUID id, PublicacionUpdateDto dto) {
        Publicacion p = obtener(id);
        if (dto.getTitulo() != null && !dto.getTitulo().isBlank()) p.setTitulo(dto.getTitulo());
        if (dto.getResumen() != null) p.setResumen(dto.getResumen());
        p.setFechaActualizacion(Instant.now());
        return publicacionRepository.save(p);
    }

    @Transactional
    public void eliminar(UUID id) { publicacionRepository.deleteById(id); }

    // ---------- TRANSICIONES Y EVENTOS ----------
    @Transactional
    public Publicacion enviarRevision(UUID id) {
        Publicacion p = obtener(id);
        validarEstado(p, EstadoPublicacion.BORRADOR);
        p.setEstado(EstadoPublicacion.EN_REVISION);
        p.setVersionActual(p.getVersionActual() + 1);
        p.setFechaActualizacion(Instant.now());
        publicacionRepository.save(p);

        // Evento: publication.submitted
        saveOutbox(p, "publication.submitted", Map.of(
                "type", "publication.submitted",
                "publicationId", p.getId().toString(),
                "titulo", p.getTitulo(),
                "autorPrincipalId", p.getAutorPrincipalId(),
                "version", p.getVersionActual(),
                "at", Instant.now().toString()
        ));
        return p;
    }

    @Transactional
    public Publicacion aprobar(UUID id) {
        Publicacion p = obtener(id);
        validarEstado(p, EstadoPublicacion.EN_REVISION);
        p.setEstado(EstadoPublicacion.APROBADO);
        p.setFechaActualizacion(Instant.now());
        publicacionRepository.save(p);

        saveOutbox(p, "publication.approved", Map.of(
                "type", "publication.approved",
                "publicationId", p.getId().toString(),
                "titulo", p.getTitulo(),
                "autorPrincipalId", p.getAutorPrincipalId(),
                "version", p.getVersionActual(),
                "at", Instant.now().toString()
        ));
        return p;
    }

    @Transactional
    public Publicacion publicar(UUID id) {
        Publicacion p = obtener(id);
        validarEstado(p, EstadoPublicacion.APROBADO);
        p.setEstado(EstadoPublicacion.PUBLICADO);
        p.setFechaActualizacion(Instant.now());
        publicacionRepository.save(p);

        // Evento clave que consume catálogo
        saveOutbox(p, "publication.published", Map.of(
                "type", "publication.published",
                "publicationId", p.getId().toString(),
                "titulo", p.getTitulo(),
                "tipo", p.getTipo().name(),
                "autorPrincipalId", p.getAutorPrincipalId(),
                "resumen", p.getResumen(),
                "palabras", p.getPalabrasClave(),
                "version", p.getVersionActual(),
                "at", Instant.now().toString()
        ));
        return p;
    }

    private void validarEstado(Publicacion p, EstadoPublicacion esperado) {
        if (p.getEstado() != esperado) {
            throw new IllegalStateException("Transición inválida. Esperado: " + esperado + " actual: " + p.getEstado());
        }
    }

    private void saveOutbox(Publicacion p, String routingKey, Map<String,Object> payload) {
        OutboxEvent e = new OutboxEvent();
        e.setAggregateId(p.getId().toString());
        e.setAggregateType("Publicacion");
        e.setEventType(routingKey);  // topic de RabbitMQ
        try {
            e.setPayloadJson(mapper.writeValueAsString(payload));
        } catch (JsonProcessingException ex) {
            throw new RuntimeException(ex);
        }
        e.setEstado("PENDIENTE");
        outboxRepo.save(e);
    }
}
