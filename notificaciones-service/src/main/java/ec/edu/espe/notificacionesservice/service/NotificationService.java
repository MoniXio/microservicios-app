package ec.edu.espe.notificacionesservice.service;

import ec.edu.espe.notificacionesservice.domain.Notification;
import ec.edu.espe.notificacionesservice.repo.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public Notification create(String type, String message, String userRef) {
        Notification n = new Notification();
        n.setType(type);
        n.setMessage(message);
        n.setUserRef(userRef);
        return repo.save(n);
    }

    public List<Notification> listAll() {
        return repo.findAll();
    }

    public List<Notification> listByUser(String userRef) {
        return repo.findByUserRefOrderByCreatedAtDesc(userRef);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}
