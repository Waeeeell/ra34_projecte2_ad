package ra34.projecte2.adoswa34.dto;

import ra34.projecte2.adoswa34.model.Product;
import ra34.projecte2.adoswa34.model.ProductCondition;
import java.math.BigDecimal;

public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Integer stock;
    private BigDecimal price;
    private BigDecimal rating;
    private ProductCondition condition;

    // Constructor que mapea desde la Entidad al DTO
    public ProductDTO(Product p) {
        this.id = p.getId();
        this.name = p.getName();
        this.description = p.getDescription();
        this.stock = p.getStock();
        this.price = p.getPrice();
        this.rating = p.getRating();
        this.condition = p.getCondition();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Integer getStock() {
        return stock;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public ProductCondition getCondition() {
        return condition;
    }
}
