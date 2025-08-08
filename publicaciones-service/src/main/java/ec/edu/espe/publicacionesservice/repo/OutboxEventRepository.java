package ec.edu.espe.publicacionesservice.repo;

import ec.edu.espe.publicacionesservice.domain.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, UUID> {
    List<OutboxEvent> findByEstado(String estado);
}
