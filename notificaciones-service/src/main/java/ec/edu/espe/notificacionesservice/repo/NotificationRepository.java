package ec.edu.espe.notificacionesservice.repo;

import ec.edu.espe.notificacionesservice.domain.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {
    List<Notification> findByUserRefOrderByCreatedAtDesc(String userRef);
}
