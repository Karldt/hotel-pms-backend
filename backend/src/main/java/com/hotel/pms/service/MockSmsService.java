package com.hotel.pms.service;

import com.hotel.pms.model.CommunicationLog;
import com.hotel.pms.model.Guest;
import com.hotel.pms.repository.CommunicationLogRepository;
import com.hotel.pms.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@ConditionalOnProperty(name = "app.sms.enabled", havingValue = "false", matchIfMissing = true)
public class MockSmsService implements CommunicationService {

    private final GuestRepository guestRepository;
    private final CommunicationLogRepository logRepository;

    @Autowired
    public MockSmsService(GuestRepository guestRepository, CommunicationLogRepository logRepository) {
        this.guestRepository = guestRepository;
        this.logRepository = logRepository;
    }

    @Override
    public void send(Long guestId, String channel, String subject, String body) {
        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + guestId));

        CommunicationLog log = new CommunicationLog();
        log.setGuest(guest);
        log.setChannel(channel != null ? channel : "SMS");
        log.setRecipient(guest.getPhone() != null ? guest.getPhone() : "");
        log.setSubject(subject);
        log.setBody(body);
        log.setStatus("SIMULATED");
        log.setSentAt(LocalDateTime.now());
        logRepository.save(log);

        System.out.println("[MOCK SMS] To: " + (guest.getPhone() != null ? guest.getPhone() : "N/A") + " | Body: " + body);
    }
}