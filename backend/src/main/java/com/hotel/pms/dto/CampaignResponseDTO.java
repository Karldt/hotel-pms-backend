package com.hotel.pms.dto;

import java.time.LocalDateTime;

public class CampaignResponseDTO {

    private Long id;
    private String name;
    private String status;
    private LocalDateTime sentAt;

    public CampaignResponseDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
}