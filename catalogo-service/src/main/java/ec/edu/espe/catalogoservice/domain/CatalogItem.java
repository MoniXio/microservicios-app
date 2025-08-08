package ec.edu.espe.catalogoservice.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "catalog_item")
public class CatalogItem {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String publicationId;     // UUID de la publicación (string)

    @Column(nullable = false)
    private String titulo;

    private String tipo;              // ARTICULO | LIBRO
    private String autorPrincipal;    // nombre o id, depende del payload que mandes
    private String resumen;
    private String palabras;          // palabras clave concatenadas (simple index)

    private Instant fechaPublicacion = Instant.now();

    // getters/setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getPublicationId() { return publicationId; }
    public void setPublicationId(String publicationId) { this.publicationId = publicationId; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getAutorPrincipal() { return autorPrincipal; }
    public void setAutorPrincipal(String autorPrincipal) { this.autorPrincipal = autorPrincipal; }
    public String getResumen() { return resumen; }
    public void setResumen(String resumen) { this.resumen = resumen; }
    public String getPalabras() { return palabras; }
    public void setPalabras(String palabras) { this.palabras = palabras; }
    public Instant getFechaPublicacion() { return fechaPublicacion; }
    public void setFechaPublicacion(Instant fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }
}
