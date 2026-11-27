package com.hotel.pms.dto;

import jakarta.validation.constraints.NotNull;

public class RestaurantOrderRequestDTO {

    private Long tableId;
    private Long guestId;
    private Long folioId;
    private String waiterName;

    public RestaurantOrderRequestDTO() {
    }

    public Long getTableId() { return tableId; }
    public void setTableId(Long tableId) { this.tableId = tableId; }

    public Long getGuestId() { return guestId; }
    public void setGuestId(Long guestId) { this.guestId = guestId; }

    public Long getFolioId() { return folioId; }
    public void setFolioId(Long folioId) { this.folioId = folioId; }

    public String getWaiterName() { return waiterName; }
    public void setWaiterName(String waiterName) { this.waiterName = waiterName; }
}