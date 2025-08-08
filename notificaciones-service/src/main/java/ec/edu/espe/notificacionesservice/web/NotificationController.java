package ec.edu.espe.notificacionesservice.web;

import ec.edu.espe.notificacionesservice.domain.Notification;
import ec.edu.espe.notificacionesservice.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/notif")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping("/notifications")
    public List<Notification> listAll() {
        return service.listAll();
    }

    @GetMapping("/notifications/user/{userRef}")
    public List<Notification> listByUser(@PathVariable String userRef) {
        return service.listByUser(userRef);
    }

    @DeleteMapping("/notifications/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of("ok", true));
    }
}
