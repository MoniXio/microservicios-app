package ec.edu.espe.catalogoservice.repo;

import ec.edu.espe.catalogoservice.domain.CatalogItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CatalogItemRepository extends JpaRepository<CatalogItem, UUID> {
    Optional<CatalogItem> findByPublicationId(String publicationId);
    List<CatalogItem> findByTituloContainingIgnoreCase(String titulo);
    List<CatalogItem> findByTipo(String tipo);
}
