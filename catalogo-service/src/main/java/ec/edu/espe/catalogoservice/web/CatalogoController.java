package ec.edu.espe.catalogoservice.web;

import ec.edu.espe.catalogoservice.domain.CatalogItem;
import ec.edu.espe.catalogoservice.service.CatalogoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/cat")
public class CatalogoController {

    private final CatalogoService service;

    public CatalogoController(CatalogoService service) { this.service = service; }

    @PostMapping("/items")
    public ResponseEntity<?> crear(@Valid @RequestBody CatalogItem item) {
        CatalogItem saved = service.crear(item);
        return ResponseEntity.created(URI.create("/cat/items/" + saved.getId()))
                .body(Map.of("ok", true, "id", saved.getId()));
    }

    @GetMapping("/items")
    public List<CatalogItem> listar() { return service.listar(); }

    @GetMapping("/items/{id}")
    public CatalogItem obtener(@PathVariable UUID id) { return service.obtener(id); }

    @DeleteMapping("/items/{id}")
    public Map<String, Object> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return Map.of("ok", true);
    }
}
