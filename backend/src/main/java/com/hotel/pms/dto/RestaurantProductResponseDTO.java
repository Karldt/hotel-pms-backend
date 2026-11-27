package com.hotel.pms.dto;

import com.hotel.pms.model.RestaurantProduct;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RestaurantProductResponseDTO {

    private Long id;
    private String name;
    private RestaurantProduct.Category category;
    private BigDecimal price;
    private BigDecimal taxRate;
    private RestaurantProduct.Outlet outlet;
    private Boolean active;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RestaurantProductResponseDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public RestaurantProduct.Category getCategory() { return category; }
    public void setCategory(RestaurantProduct.Category category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getTaxRate() { return taxRate; }
    public void setTaxRate(BigDecimal taxRate) { this.taxRate = taxRate; }

    public RestaurantProduct.Outlet getOutlet() { return outlet; }
    public void setOutlet(RestaurantProduct.Outlet outlet) { this.outlet = outlet; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}