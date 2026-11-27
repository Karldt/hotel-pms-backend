package com.hotel.pms.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class AuditoriumReservationRequestDTO {

    @NotNull(message = "El id del auditorio es obligatorio")
    private Long auditoriumId;

    @NotNull(message = "El id del huésped es obligatorio")
    private Long guestId;

    private Long folioId;

    @NotNull(message = "La fecha/hora de inicio es obligatoria")
    private LocalDateTime startTime;

    @NotNull(message = "La fecha/hora de fin es obligatoria")
    private LocalDateTime endTime;

    @NotNull(message = "El tipo de evento es obligatorio")
    private String eventType;

    private String notes;

    public AuditoriumReservationRequestDTO() {
    }

    public Long getAuditoriumId() { return auditoriumId; }
    public void setAuditoriumId(Long auditoriumId) { this.auditoriumId = auditoriumId; }

    public Long getGuestId() { return guestId; }
    public void setGuestId(Long guestId) { this.guestId = guestId; }

    public Long getFolioId() { return folioId; }
    public void setFolioId(Long folioId) { this.folioId = folioId; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}