package com.hotel.pms.dto;

import com.hotel.pms.model.RestaurantTable;
import java.time.LocalDateTime;

public class RestaurantTableResponseDTO {

    private Long id;
    private String tableNumber;
    private Integer capacity;
    private RestaurantTable.TableStatus status;
    private String location;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RestaurantTableResponseDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTableNumber() { return tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public RestaurantTable.TableStatus getStatus() { return status; }
    public void setStatus(RestaurantTable.TableStatus status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}