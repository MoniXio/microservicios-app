package ec.edu.espe.notificacionesservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/notif/health")
    public String health() { return "OK notificaciones-service"; }
}
