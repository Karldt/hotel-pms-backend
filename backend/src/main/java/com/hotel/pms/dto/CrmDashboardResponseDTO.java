package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class CrmDashboardResponseDTO {

    public static class TopSpenderDTO {
        private String guestName;
        private BigDecimal totalSpent;

        public TopSpenderDTO() {
        }

        public TopSpenderDTO(String guestName, BigDecimal totalSpent) {
            this.guestName = guestName;
            this.totalSpent = totalSpent;
        }

        public String getGuestName() { return guestName; }
        public void setGuestName(String guestName) { this.guestName = guestName; }

        public BigDecimal getTotalSpent() { return totalSpent; }
        public void setTotalSpent(BigDecimal totalSpent) { this.totalSpent = totalSpent; }
    }

    private long totalGuests;
    private List<TopSpenderDTO> topSpenders;
    private long vipCount;
    private Map<String, BigDecimal> revenueBySegment;

    public CrmDashboardResponseDTO() {
    }

    public long getTotalGuests() { return totalGuests; }
    public void setTotalGuests(long totalGuests) { this.totalGuests = totalGuests; }

    public List<TopSpenderDTO> getTopSpenders() { return topSpenders; }
    public void setTopSpenders(List<TopSpenderDTO> topSpenders) { this.topSpenders = topSpenders; }

    public long getVipCount() { return vipCount; }
    public void setVipCount(long vipCount) { this.vipCount = vipCount; }

    public Map<String, BigDecimal> getRevenueBySegment() { return revenueBySegment; }
    public void setRevenueBySegment(Map<String, BigDecimal> revenueBySegment) { this.revenueBySegment = revenueBySegment; }
}