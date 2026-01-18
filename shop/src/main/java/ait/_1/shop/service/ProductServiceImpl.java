package ait._1.shop.service;

import ait._1.shop.exception.handling.exceptions.ProductNotFoundException;
import ait._1.shop.model.dto.ProductDTO;
import ait._1.shop.model.entity.Product;
import ait._1.shop.repository.ProductRepository;
import ait._1.shop.service.interfaces.ProductService;
import ait._1.shop.service.mapping.ProductMappingService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.logging.LogManager;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductMappingService productMappingService;
    private final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    public ProductServiceImpl(ProductRepository repository, ProductMappingService productMappingService) {
        this.repository = repository;
        this.productMappingService = productMappingService;
    }

    @Override
    public ProductDTO saveProduct(ProductDTO productDTO) {
        Product product = productMappingService.mapDtoToEntity(productDTO);
        return productMappingService.mapEntityToDto(repository.save(product));
    }

    @Override
    public ProductDTO getById(Long id) {
//        Product product = repository.findById(id).orElse(null);
//        if(product == null || !product.isActive()) return null;
//        return productMappingService.mapEntityToDto(product);
        Product product = getEntityById(id);
        return productMappingService.mapEntityToDto(product);
    }

    @Override
    public Product getEntityById(Long id) {
        return repository.findById(id)
                .filter(Product::isActive)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public List<ProductDTO> getAllActiveProducts() {

        logger.info("Info level message");
        logger.warn("Warn level message");
        logger.error("Error level message");

        return repository.findAll().stream()
                .filter(Product::isActive)
                .map(productMappingService::mapEntityToDto)
                .toList();
    }

    @Override
    public ProductDTO update(Long id, ProductDTO productDTO) {
        Product product = getEntityById(id);
        product.setPrice(productDTO.getPrice());
        product.setTitle(productDTO.getTitle());
        repository.save(product);
        return productMappingService.mapEntityToDto(product);
    }

    @Override
    public ProductDTO deleteById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Product with id " + id + " not found"));

        repository.delete(product);
        return productMappingService.mapEntityToDto(product);
    }

    @Override
    public ProductDTO deleteByTitle(String title) {
        return null;
    }

    @Override
    public ProductDTO restoreProductById(Long id) {
        return null;
    }

    @Override
    public long getProductCount() {
        return 0;
    }

    @Override
    public BigDecimal getTotalPrice() {
        return null;
    }

    @Override
    public BigDecimal getAveragePrice() {
        return null;
    }

    @Override
    @Transactional
    public void attachImage(String imageUrl, String productTitle) {
        repository.findByTitle(productTitle)
                .orElseThrow(() -> new ProductNotFoundException(productTitle))
                .setImage(imageUrl);
    }
}
