package juliabakery.julia_bakery_backend.repos;

import java.util.List;
import juliabakery.julia_bakery_backend.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findAllByProductCategoriesId(Long id);

}
