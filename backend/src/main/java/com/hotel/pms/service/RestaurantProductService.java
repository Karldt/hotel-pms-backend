package com.hotel.pms.service;

import com.hotel.pms.model.RestaurantProduct;
import com.hotel.pms.repository.RestaurantProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantProductService {

    private final RestaurantProductRepository productRepository;

    public RestaurantProductService(RestaurantProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<RestaurantProduct> getAll() {
        return productRepository.findAll();
    }

    public List<RestaurantProduct> getByOutlet(RestaurantProduct.Outlet outlet) {
        return productRepository.findByOutlet(outlet);
    }

    public List<RestaurantProduct> getActive() {
        return productRepository.findByActiveTrue();
    }

    public RestaurantProduct getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con id: " + id));
    }

    public RestaurantProduct create(RestaurantProduct product) {
        if (product.getActive() == null) {
            product.setActive(true);
        }
        return productRepository.save(product);
    }

    public RestaurantProduct update(Long id, RestaurantProduct updated) {
        RestaurantProduct existing = getById(id);
        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setTaxRate(updated.getTaxRate());
        existing.setOutlet(updated.getOutlet());
        existing.setActive(updated.getActive());
        existing.setDescription(updated.getDescription());
        return productRepository.save(existing);
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Producto no encontrado con id: " + id);
        }
        productRepository.deleteById(id);
    }
}