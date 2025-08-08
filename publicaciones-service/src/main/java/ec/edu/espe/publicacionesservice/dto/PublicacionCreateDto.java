package ec.edu.espe.publicacionesservice.dto;

import ec.edu.espe.publicacionesservice.domain.TipoPublicacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class PublicacionCreateDto {
    @NotNull
    private TipoPublicacion tipo;
    @NotBlank
    private String titulo;
    private String resumen;
    private List<String> palabrasClave;

    // Campos específicos (opcionales) para Artículo/Libro
    private String revistaObjetivo;
    private String seccion;
    private String referenciasBibliograficas;

    private String isbn;
    private Integer numeroPaginas;
    private String edicion;

    // getters/setters
    public TipoPublicacion getTipo() { return tipo; }
    public void setTipo(TipoPublicacion tipo) { this.tipo = tipo; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getResumen() { return resumen; }
    public void setResumen(String resumen) { this.resumen = resumen; }
    public List<String> getPalabrasClave() { return palabrasClave; }
    public void setPalabrasClave(List<String> palabrasClave) { this.palabrasClave = palabrasClave; }
    public String getRevistaObjetivo() { return revistaObjetivo; }
    public void setRevistaObjetivo(String revistaObjetivo) { this.revistaObjetivo = revistaObjetivo; }
    public String getSeccion() { return seccion; }
    public void setSeccion(String seccion) { this.seccion = seccion; }
    public String getReferenciasBibliograficas() { return referenciasBibliograficas; }
    public void setReferenciasBibliograficas(String referenciasBibliograficas) { this.referenciasBibliograficas = referenciasBibliograficas; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getNumeroPaginas() { return numeroPaginas; }
    public void setNumeroPaginas(Integer numeroPaginas) { this.numeroPaginas = numeroPaginas; }
    public String getEdicion() { return edicion; }
    public void setEdicion(String edicion) { this.edicion = edicion; }
}
