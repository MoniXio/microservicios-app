package ec.edu.espe.publicacionesservice.repo;

import ec.edu.espe.publicacionesservice.domain.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ArticuloRepository extends JpaRepository<Articulo, UUID> { }
