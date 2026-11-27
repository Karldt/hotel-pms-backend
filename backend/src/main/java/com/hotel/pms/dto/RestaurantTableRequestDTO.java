package com.hotel.pms.dto;

import com.hotel.pms.model.RestaurantTable;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RestaurantTableRequestDTO {

    @NotBlank(message = "El número de mesa es obligatorio")
    @Size(max = 20)
    private String tableNumber;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad mínima es 1")
    private Integer capacity;

    private RestaurantTable.TableStatus status;

    @Size(max = 100)
    private String location;

    public RestaurantTableRequestDTO() {
    }

    public String getTableNumber() { return tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public RestaurantTable.TableStatus getStatus() { return status; }
    public void setStatus(RestaurantTable.TableStatus status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}