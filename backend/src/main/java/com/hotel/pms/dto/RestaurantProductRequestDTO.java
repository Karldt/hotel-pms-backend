package com.hotel.pms.dto;

import com.hotel.pms.model.RestaurantProduct;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class RestaurantProductRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150)
    private String name;

    @NotNull(message = "La categoría es obligatoria")
    private RestaurantProduct.Category category;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser positivo")
    private BigDecimal price;

    private BigDecimal taxRate;

    @NotNull(message = "El outlet es obligatorio")
    private RestaurantProduct.Outlet outlet;

    private Boolean active;

    @Size(max = 500)
    private String description;

    public RestaurantProductRequestDTO() {
    }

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
}