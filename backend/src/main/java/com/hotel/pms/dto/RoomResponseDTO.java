package com.hotel.pms.dto;

import com.hotel.pms.model.Room;
import java.math.BigDecimal;

public class RoomResponseDTO {

    private Long id;
    private String roomNumber;
    private Room.RoomType roomType;
    private Integer floor;
    private Integer capacity;
    private BigDecimal pricePerNight;
    private Room.RoomStatus status;
    private String description;

    public RoomResponseDTO() {
    }

    public RoomResponseDTO(Long id, String roomNumber, Room.RoomType roomType, Integer floor,
                           Integer capacity, BigDecimal pricePerNight, Room.RoomStatus status, String description) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.floor = floor;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.status = status;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public Room.RoomType getRoomType() { return roomType; }
    public void setRoomType(Room.RoomType roomType) { this.roomType = roomType; }

    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public BigDecimal getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }

    public Room.RoomStatus getStatus() { return status; }
    public void setStatus(Room.RoomStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}