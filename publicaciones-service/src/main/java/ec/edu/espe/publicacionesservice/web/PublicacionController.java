package ec.edu.espe.publicacionesservice.web;

import ec.edu.espe.publicacionesservice.domain.Publicacion;
import ec.edu.espe.publicacionesservice.dto.PublicacionCreateDto;
import ec.edu.espe.publicacionesservice.dto.PublicacionUpdateDto;
import ec.edu.espe.publicacionesservice.service.PublicacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/pub")
public class PublicacionController {

    private final PublicacionService service;

    public PublicacionController(PublicacionService service) {
        this.service = service;
    }

    @PostMapping("/publicaciones")
    public ResponseEntity<?> crear(@Valid @RequestBody PublicacionCreateDto dto,
                                   Authentication auth) {
        // El "sub" del JWT es el email; en un escenario real, mapearías al ID del autor desde auth-service
        String autorPrincipalId = auth != null ? auth.getName() : "anon";
        Publicacion p = service.crear(dto, autorPrincipalId);
        return ResponseEntity.created(URI.create("/pub/publicaciones/" + p.getId()))
                .body(Map.of("ok", true, "id", p.getId()));
    }

    @GetMapping("/publicaciones")
    public List<Publicacion> listar() {
        return service.listar();
    }

    @GetMapping("/publicaciones/{id}")
    public Publicacion obtener(@PathVariable UUID id) {
        return service.obtener(id);
    }

    @PutMapping("/publicaciones/{id}")
    public Publicacion actualizar(@PathVariable UUID id,
                                  @RequestBody PublicacionUpdateDto dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/publicaciones/{id}")
    public Map<String, Object> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return Map.of("ok", true);
    }
    @PostMapping("/publicaciones/{id}/enviar-revision")
    public Publicacion enviarRevision(@PathVariable UUID id) {
        return service.enviarRevision(id);
    }

    @PostMapping("/publicaciones/{id}/aprobar")
    public Publicacion aprobar(@PathVariable UUID id) {
        return service.aprobar(id);
    }

    @PostMapping("/publicaciones/{id}/publicar")
    public Publicacion publicar(@PathVariable UUID id) {
        return service.publicar(id);
    }
}
