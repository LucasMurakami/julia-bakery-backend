package juliabakery.julia_bakery_backend.repos;

import juliabakery.julia_bakery_backend.domain.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
}
