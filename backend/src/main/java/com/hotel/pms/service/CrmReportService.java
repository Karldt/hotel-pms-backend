package com.hotel.pms.service;

import com.hotel.pms.model.Guest;
import com.hotel.pms.model.GuestProfile;
import com.hotel.pms.repository.GuestProfileRepository;
import com.hotel.pms.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CrmReportService {

    private final GuestRepository guestRepository;
    private final GuestProfileRepository profileRepository;

    public CrmReportService(GuestRepository guestRepository, GuestProfileRepository profileRepository) {
        this.guestRepository = guestRepository;
        this.profileRepository = profileRepository;
    }

    public Map<String, Object> generateDashboard() {
        Map<String, Object> dashboard = new LinkedHashMap<>();

        long totalGuests = guestRepository.count();
        dashboard.put("totalGuests", totalGuests);

        List<GuestProfile> allProfiles = profileRepository.findAll();
        List<GuestProfile> topSpenders = allProfiles.stream()
                .sorted(Comparator.comparing((GuestProfile p) -> p.getTotalSpent() != null ? p.getTotalSpent() : BigDecimal.ZERO).reversed())
                .limit(5)
                .collect(java.util.stream.Collectors.toList());
        dashboard.put("topSpenders", topSpenders);

        long vipCount = profileRepository.findBySegmentIgnoreCase("VIP").size();
        dashboard.put("vipCount", vipCount);

        Map<String, BigDecimal> revenueBySegment = new LinkedHashMap<>();
        for (GuestProfile profile : allProfiles) {
            String segment = profile.getSegment() != null ? profile.getSegment() : "SIN_SEGMENTO";
            BigDecimal spent = profile.getTotalSpent() != null ? profile.getTotalSpent() : BigDecimal.ZERO;
            revenueBySegment.merge(segment, spent, BigDecimal::add);
        }
        dashboard.put("revenueBySegment", revenueBySegment);

        return dashboard;
    }
}