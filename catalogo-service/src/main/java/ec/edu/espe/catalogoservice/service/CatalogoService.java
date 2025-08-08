package ec.edu.espe.catalogoservice.service;

import ec.edu.espe.catalogoservice.domain.CatalogItem;
import ec.edu.espe.catalogoservice.repo.CatalogItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class CatalogoService {

    private final CatalogItemRepository repo;

    public CatalogoService(CatalogItemRepository repo) { this.repo = repo; }

    public CatalogItem crear(CatalogItem item) {
        return repo.save(item);
    }

    public List<CatalogItem> listar() { return repo.findAll(); }

    public CatalogItem obtener(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("No encontrado"));
    }

    public void eliminar(UUID id) { repo.deleteById(id); }
}
