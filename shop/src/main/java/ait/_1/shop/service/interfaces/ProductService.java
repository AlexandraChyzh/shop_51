package ait._1.shop.service.interfaces;

import ait._1.shop.model.dto.ProductDTO;
import ait._1.shop.model.entity.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    ProductDTO saveProduct(ProductDTO productDTO);
    ProductDTO getById(Long id);
    Product getEntityById(Long id);
    List<ProductDTO> getAllActiveProducts();
    ProductDTO update(Long id, ProductDTO productDTO);
    ProductDTO deleteById(Long id);
    ProductDTO deleteByTitle(String title);
    ProductDTO restoreProductById(Long id);
    long getProductCount();
    BigDecimal getTotalPrice();
    BigDecimal getAveragePrice();

    void attachImage(String url, String productTitle);
}
