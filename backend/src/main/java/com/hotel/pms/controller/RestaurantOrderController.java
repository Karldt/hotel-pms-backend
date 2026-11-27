package com.hotel.pms.controller;

import com.hotel.pms.dto.OrderItemRequestDTO;
import com.hotel.pms.dto.RestaurantOrderResponseDTO;
import com.hotel.pms.dto.RestaurantOrderRequestDTO;
import com.hotel.pms.model.RestaurantOrder;
import com.hotel.pms.service.RestaurantOrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurant-orders")
public class RestaurantOrderController {

    private final RestaurantOrderService orderService;

    public RestaurantOrderController(RestaurantOrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantOrderResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderResponse(id));
    }

    @PostMapping
    public ResponseEntity<RestaurantOrderResponseDTO> create(@Valid @RequestBody RestaurantOrderRequestDTO request) {
        RestaurantOrder saved = orderService.createOrder(request.getTableId(), request.getGuestId(),
                request.getFolioId(), request.getWaiterName());
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.getOrderResponse(saved.getId()));
    }

    @PostMapping("/{id}/items")
    public ResponseEntity<RestaurantOrderResponseDTO> addItem(@PathVariable Long id,
                                                              @Valid @RequestBody OrderItemRequestDTO request) {
        orderService.addItem(id, request.getProductId(), request.getQuantity(), request.getNotes(),
                request.getAssignedGuestId());
        return ResponseEntity.ok(orderService.getOrderResponse(id));
    }

    @DeleteMapping("/{id}/items/{itemId}")
    public ResponseEntity<RestaurantOrderResponseDTO> removeItem(@PathVariable Long id,
                                                                  @PathVariable Long itemId) {
        orderService.removeItem(id, itemId);
        return ResponseEntity.ok(orderService.getOrderResponse(id));
    }

    @PatchMapping("/{id}/close")
    public ResponseEntity<RestaurantOrderResponseDTO> close(@PathVariable Long id) {
        orderService.closeOrder(id);
        return ResponseEntity.ok(orderService.getOrderResponse(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<RestaurantOrderResponseDTO> cancel(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok(orderService.getOrderResponse(id));
    }
}