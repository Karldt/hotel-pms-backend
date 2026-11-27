package com.hotel.pms.event;

import java.math.BigDecimal;

/**
 * Evento emitido cuando un folio se cierra (check-out / factura).
 * El LoyaltyService lo escucha para acumular puntos de fidelización.
 */
public class FolioClosedEvent {

    private final Long guestId;
    private final BigDecimal totalAmount;

    public FolioClosedEvent(Long guestId, BigDecimal totalAmount) {
        this.guestId = guestId;
        this.totalAmount = totalAmount;
    }

    public Long getGuestId() {
        return guestId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}