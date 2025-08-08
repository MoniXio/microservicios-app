package ec.edu.espe.publicacionesservice.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "articulo")
@PrimaryKeyJoinColumn(name = "publicacion_id")
public class Articulo extends Publicacion {

    private String revistaObjetivo;
    private String seccion;
    @Column(length = 4000)
    private String referenciasBibliograficas;

    public String getRevistaObjetivo() { return revistaObjetivo; }
    public void setRevistaObjetivo(String revistaObjetivo) { this.revistaObjetivo = revistaObjetivo; }
    public String getSeccion() { return seccion; }
    public void setSeccion(String seccion) { this.seccion = seccion; }
    public String getReferenciasBibliograficas() { return referenciasBibliograficas; }
    public void setReferenciasBibliograficas(String referenciasBibliograficas) { this.referenciasBibliograficas = referenciasBibliograficas; }
}

