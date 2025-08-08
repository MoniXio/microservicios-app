package ec.edu.espe.publicacionesservice.repo;

import ec.edu.espe.publicacionesservice.domain.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LibroRepository extends JpaRepository<Libro, UUID> { }
