package ait._1.shop.model.dto;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;


public class ProductDTO {


    private Long id;
    private String title;
    private BigDecimal price;
    private String image;

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public ProductDTO() {
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductDTO dto = (ProductDTO) o;
        return Objects.equals(id, dto.id) && Objects.equals(title, dto.title) && Objects.equals(price, dto.price) && Objects.equals(image, dto.image);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, price, image);
    }

    @Override
    public String toString() {
        return String.format("ProductDTO: id - %d, title - %s, price - %s", id, title, price);
    }

}
