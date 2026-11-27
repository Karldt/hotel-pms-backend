package com.hotel.pms.service;

import com.hotel.pms.model.CommunicationLog;
import com.hotel.pms.model.Guest;
import com.hotel.pms.repository.CommunicationLogRepository;
import com.hotel.pms.repository.GuestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommunicationServiceTest {

    @Mock
    private GuestRepository guestRepository;

    @Mock
    private CommunicationLogRepository logRepository;

    @InjectMocks
    private MockEmailService emailService;

    private Guest sampleGuest;

    @BeforeEach
    void setUp() {
        sampleGuest = new Guest();
        sampleGuest.setId(10L);
        sampleGuest.setFullName("Juan Perez");
        sampleGuest.setEmail("juan@example.com");
        sampleGuest.setPhone("3001234567");
    }

    @Test
    void send_ShouldCreateCommunicationLogWithSimulatedStatus() {
        when(guestRepository.findById(10L)).thenReturn(Optional.of(sampleGuest));
        when(logRepository.save(any(CommunicationLog.class))).thenAnswer(inv -> inv.getArgument(0));

        emailService.send(10L, "EMAIL", "Bienvenido", "Hola Juan");

        ArgumentCaptor<CommunicationLog> captor = ArgumentCaptor.forClass(CommunicationLog.class);
        verify(logRepository, times(1)).save(captor.capture());
        CommunicationLog saved = captor.getValue();
        assertEquals("SIMULATED", saved.getStatus());
        assertEquals("juan@example.com", saved.getRecipient());
        assertEquals("Bienvenido", saved.getSubject());
        assertNotNull(saved.getSentAt());
    }

    @Test
    void send_WithNonExistentGuest_ShouldThrowIllegalArgumentException() {
        when(guestRepository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            emailService.send(99L, "EMAIL", "Asunto", "Cuerpo");
        });
        assertTrue(ex.getMessage().toLowerCase().contains("huésped") || ex.getMessage().toLowerCase().contains("encontrado"));
        verify(logRepository, never()).save(any(CommunicationLog.class));
    }
}