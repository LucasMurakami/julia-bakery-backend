package juliabakery.julia_bakery_backend.repos;

import juliabakery.julia_bakery_backend.domain.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
}
