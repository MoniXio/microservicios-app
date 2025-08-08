package ec.edu.espe.catalogoservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/cat/health")
    public String health() { return "OK catalogo-service"; }
}
