package ec.edu.espe.publicacionesservice.repo;

import ec.edu.espe.publicacionesservice.domain.Publicacion;
import ec.edu.espe.publicacionesservice.domain.EstadoPublicacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PublicacionRepository extends JpaRepository<Publicacion, UUID> {
    List<Publicacion> findByEstado(EstadoPublicacion estado);
}
