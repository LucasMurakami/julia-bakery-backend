package juliabakery.julia_bakery_backend.mapper;

import juliabakery.julia_bakery_backend.domain.ProductCategory;
import juliabakery.julia_bakery_backend.model.ProductCategoryDTO;
import org.springframework.stereotype.Component;


@Component
public class ProductCategoryMapper implements GenericMapper<ProductCategoryDTO, ProductCategory> {

    @Override
    public ProductCategoryDTO toDTO(final ProductCategory productCategory) {
        final ProductCategoryDTO productCategoryDTO = new ProductCategoryDTO();
        productCategoryDTO.setId(productCategory.getId());
        productCategoryDTO.setName(productCategory.getName());
        productCategoryDTO.setLabel(productCategory.getLabel());
        return productCategoryDTO;
    }

    @Override
    public ProductCategory toEntity(final ProductCategoryDTO productCategoryDTO,
            final ProductCategory productCategory) {
        productCategory.setName(productCategoryDTO.getName());
        productCategory.setLabel(productCategoryDTO.getLabel());
        return productCategory;
    }

}
