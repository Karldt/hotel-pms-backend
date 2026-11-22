package com.hotel.pms.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * DTO de entrada para crear/actualizar Habitacion.
 * Incluye validaciones para garantizar datos correctos desde el cliente.
 */
public class RoomRequestDTO {

    @NotBlank(message = "El número de habitación es obligatorio")
    @Size(max = 10, message = "El número de habitación no puede exceder 10 caracteres")
    private String roomNumber;

    @NotBlank(message = "El tipo de habitación es obligatorio")
    @Size(max = 50, message = "El tipo de habitación no puede exceder 50 caracteres")
    private String roomType;

    @NotNull(message = "El piso es obligatorio")
    @Min(value = 1, message = "El piso debe ser mayor o igual a 1")
    private Integer floor;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad mínima es 1 persona")
    private Integer capacity;

    @NotNull(message = "El precio por noche es obligatorio")
    @Positive(message = "El precio por noche debe ser positivo")
    private BigDecimal pricePerNight;

    @Size(max = 20, message = "El estado no puede exceder 20 caracteres")
    private String status;

    private String description;

    // Constructor vacío
    public RoomRequestDTO() {
    }

    // Constructor completo
    public RoomRequestDTO(String roomNumber, String roomType, Integer floor,
                          Integer capacity, BigDecimal pricePerNight, String status, String description) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.floor = floor;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.status = status;
        this.description = description;
    }

    // Getters y Setters para todos los campos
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
