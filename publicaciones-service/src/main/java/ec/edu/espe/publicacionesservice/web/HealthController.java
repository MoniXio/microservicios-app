package ec.edu.espe.publicacionesservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/pub/health")
    public String health() {
        return "OK publicaciones-service";
    }
}
