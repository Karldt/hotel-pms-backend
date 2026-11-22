package com.hotel.pms.dto;

import java.math.BigDecimal;

/**
 * DTO de salida para Habitacion.
 * Expone al cliente solo la información necesaria, sin la entidad JPA.
 */
public class RoomResponseDTO {

    private Long id;
    private String roomNumber;
    private String roomType;
    private Integer floor;
    private Integer capacity;
    private BigDecimal pricePerNight;
    private String status;
    private String description;

    // Constructor vacío
    public RoomResponseDTO() {
    }

    // Constructor completo
    public RoomResponseDTO(Long id, String roomNumber, String roomType, Integer floor,
                           Integer capacity, BigDecimal pricePerNight, String status, String description) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.floor = floor;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.status = status;
        this.description = description;
    }

    // Getters y Setters para todos los campos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public BigDecimal getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
