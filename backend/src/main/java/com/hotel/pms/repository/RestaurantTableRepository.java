package com.hotel.pms.repository;

import com.hotel.pms.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {
    List<RestaurantTable> findByStatus(RestaurantTable.TableStatus status);
    Optional<RestaurantTable> findByTableNumber(String tableNumber);
}