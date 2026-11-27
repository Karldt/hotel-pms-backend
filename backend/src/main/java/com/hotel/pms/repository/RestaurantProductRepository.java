package com.hotel.pms.repository;

import com.hotel.pms.model.RestaurantProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantProductRepository extends JpaRepository<RestaurantProduct, Long> {
    List<RestaurantProduct> findByActiveTrue();
    List<RestaurantProduct> findByOutlet(RestaurantProduct.Outlet outlet);
}