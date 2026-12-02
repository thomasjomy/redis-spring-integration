package in.jt.tia.dataservice;

import in.jt.tia.domain.Product;
import in.jt.tia.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductDataService {

    private final ProductRepository productRepository;

    public ProductDataService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Cacheable(value = "products", key = "#id")
    public Product findProduct(String id) {
        return productRepository.findById(id);
    }

    @CacheEvict(value = "products", key = "#id")
    public void removeProduct(String id) {
        productRepository.deleteById(id);
    }
}
