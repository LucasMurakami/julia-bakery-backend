package juliabakery.julia_bakery_backend.service;

import java.util.List;
import juliabakery.julia_bakery_backend.domain.Product;
import juliabakery.julia_bakery_backend.events.BeforeDeleteProductCategory;
import juliabakery.julia_bakery_backend.mapper.ProductMapper;
import juliabakery.julia_bakery_backend.model.ProductDTO;
import juliabakery.julia_bakery_backend.repos.ProductRepository;
import juliabakery.julia_bakery_backend.util.NotFoundException;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(rollbackFor = Exception.class)
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(final ProductRepository productRepository,
            final ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public List<ProductDTO> findAll() {
        final List<Product> products = productRepository.findAll(Sort.by("id"));
        return products.stream()
                .map(productMapper::toDTO)
                .toList();
    }

    public ProductDTO get(final Long id) {
        return productRepository.findById(id)
                .map(productMapper::toDTO)
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final ProductDTO productDTO) {
        final Product product = new Product();
        productMapper.toEntity(productDTO, product);
        return productRepository.save(product).getId();
    }

    public void update(final Long id, final ProductDTO productDTO) {
        final Product product = productRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        productMapper.toEntity(productDTO, product);
        productRepository.save(product);
    }

    public void delete(final Long id) {
        final Product product = productRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        productRepository.delete(product);
    }

    @EventListener(BeforeDeleteProductCategory.class)
    public void on(final BeforeDeleteProductCategory event) {
        // remove many-to-many relations at owning side
        productRepository.findAllByProductCategoriesId(event.getId()).forEach(product ->
                product.getProductCategories().removeIf(productCategory -> productCategory.getId().equals(event.getId())));
    }

}
