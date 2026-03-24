package juliabakery.julia_bakery_backend.service;

import java.util.List;
import juliabakery.julia_bakery_backend.domain.ProductCategory;
import juliabakery.julia_bakery_backend.events.BeforeDeleteProductCategory;
import juliabakery.julia_bakery_backend.mapper.ProductCategoryMapper;
import juliabakery.julia_bakery_backend.model.ProductCategoryDTO;
import juliabakery.julia_bakery_backend.repos.ProductCategoryRepository;
import juliabakery.julia_bakery_backend.util.NotFoundException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(rollbackFor = Exception.class)
public class ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;
    private final ProductCategoryMapper productCategoryMapper;
    private final ApplicationEventPublisher publisher;

    public ProductCategoryService(final ProductCategoryRepository productCategoryRepository,
            final ProductCategoryMapper productCategoryMapper,
            final ApplicationEventPublisher publisher) {
        this.productCategoryRepository = productCategoryRepository;
        this.productCategoryMapper = productCategoryMapper;
        this.publisher = publisher;
    }

    public List<ProductCategoryDTO> findAll() {
        final List<ProductCategory> productCategories = productCategoryRepository.findAll(Sort.by("id"));
        return productCategories.stream()
                .map(productCategoryMapper::toDTO)
                .toList();
    }

    public ProductCategoryDTO get(final Long id) {
        return productCategoryRepository.findById(id)
                .map(productCategoryMapper::toDTO)
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final ProductCategoryDTO productCategoryDTO) {
        final ProductCategory productCategory = new ProductCategory();
        productCategoryMapper.toEntity(productCategoryDTO, productCategory);
        return productCategoryRepository.save(productCategory).getId();
    }

    public void update(final Long id, final ProductCategoryDTO productCategoryDTO) {
        final ProductCategory productCategory = productCategoryRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        productCategoryMapper.toEntity(productCategoryDTO, productCategory);
        productCategoryRepository.save(productCategory);
    }

    public void delete(final Long id) {
        final ProductCategory productCategory = productCategoryRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteProductCategory(id));
        productCategoryRepository.delete(productCategory);
    }

}
