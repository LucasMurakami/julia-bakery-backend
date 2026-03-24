package juliabakery.julia_bakery_backend.mapper;

import java.util.HashSet;
import java.util.List;
import juliabakery.julia_bakery_backend.domain.Ingredient;
import juliabakery.julia_bakery_backend.domain.Product;
import juliabakery.julia_bakery_backend.domain.ProductCategory;
import juliabakery.julia_bakery_backend.model.ProductDTO;
import juliabakery.julia_bakery_backend.repos.IngredientRepository;
import juliabakery.julia_bakery_backend.repos.ProductCategoryRepository;
import juliabakery.julia_bakery_backend.util.NotFoundException;
import org.springframework.stereotype.Component;


@Component
public class ProductMapper implements GenericMapper<ProductDTO, Product> {

    private final ProductCategoryRepository productCategoryRepository;
    private final IngredientRepository ingredientRepository;

    public ProductMapper(final ProductCategoryRepository productCategoryRepository,
            final IngredientRepository ingredientRepository) {
        this.productCategoryRepository = productCategoryRepository;
        this.ingredientRepository = ingredientRepository;
    }

    @Override
    public ProductDTO toDTO(final Product product) {
        final ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setSlug(product.getSlug());
        productDTO.setPrice(product.getPrice());
        productDTO.setProductDescription(product.getProductDescription());
        productDTO.setFunnyDescription(product.getFunnyDescription());
        productDTO.setCalories(product.getCalories());
        productDTO.setDiscount(product.getDiscount());
        productDTO.setImage(product.getImage());
        productDTO.setBestseller(product.getBestseller());
        productDTO.setDetails(product.getDetails());
        productDTO.setProductCategories(product.getProductCategories().stream()
                .map(productCategory -> productCategory.getId())
                .toList());
        productDTO.setIngredients(product.getIngredients().stream()
                .map(ingredient -> ingredient.getId())
                .toList());
        return productDTO;
    }

    @Override
    public Product toEntity(final ProductDTO productDTO, final Product product) {
        product.setName(productDTO.getName());
        product.setSlug(productDTO.getSlug());
        product.setPrice(productDTO.getPrice());
        product.setProductDescription(productDTO.getProductDescription());
        product.setFunnyDescription(productDTO.getFunnyDescription());
        product.setCalories(productDTO.getCalories());
        product.setDiscount(productDTO.getDiscount());
        product.setImage(productDTO.getImage());
        product.setBestseller(productDTO.getBestseller());
        product.setDetails(productDTO.getDetails());

        final List<Long> productCategoryIds =
                productDTO.getProductCategories() == null ? List.of() : productDTO.getProductCategories();
        final List<ProductCategory> productCategories = productCategoryRepository.findAllById(productCategoryIds);
        if (productCategories.size() != productCategoryIds.size()) {
            throw new NotFoundException("one of productCategories not found");
        }
        product.setProductCategories(new HashSet<>(productCategories));

        final List<Long> ingredientIds =
                productDTO.getIngredients() == null ? List.of() : productDTO.getIngredients();
        final List<Ingredient> ingredients = ingredientRepository.findAllById(ingredientIds);
        if (ingredients.size() != ingredientIds.size()) {
            throw new NotFoundException("one of ingredients not found");
        }
        product.setIngredients(new HashSet<>(ingredients));

        return product;
    }

}
