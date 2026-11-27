package com.hotel.pms.repository;

import com.hotel.pms.model.RestaurantOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantOrderRepository extends JpaRepository<RestaurantOrder, Long> {
    List<RestaurantOrder> findByStatus(RestaurantOrder.OrderStatus status);
    List<RestaurantOrder> findByTableId(Long tableId);
    List<RestaurantOrder> findByGuestId(Long guestId);
}