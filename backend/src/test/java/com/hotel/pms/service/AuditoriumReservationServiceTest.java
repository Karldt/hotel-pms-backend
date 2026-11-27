package com.hotel.pms.service;

import com.hotel.pms.dto.AuditoriumReservationRequestDTO;
import com.hotel.pms.model.Auditorium;
import com.hotel.pms.model.AuditoriumReservation;
import com.hotel.pms.model.Guest;
import com.hotel.pms.repository.AuditoriumRepository;
import com.hotel.pms.repository.AuditoriumReservationRepository;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.GuestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuditoriumReservationServiceTest {

    @Mock
    private AuditoriumReservationRepository reservationRepository;

    @Mock
    private AuditoriumRepository auditoriumRepository;

    @Mock
    private GuestRepository guestRepository;

    @Mock
    private FolioRepository folioRepository;

    @InjectMocks
    private AuditoriumReservationService service;

    private Auditorium sampleAuditorium;
    private Guest sampleGuest;

    @BeforeEach
    void setUp() {
        sampleAuditorium = new Auditorium();
        sampleAuditorium.setId(1L);
        sampleAuditorium.setName("Salón Principal");
        sampleAuditorium.setPricePerHour(new BigDecimal("50000.00"));
        sampleAuditorium.setStatus(Auditorium.AuditoriumStatus.DISPONIBLE);

        sampleGuest = new Guest();
        sampleGuest.setId(10L);
        sampleGuest.setFullName("Juan Perez");
    }

    @Test
    void create_WithValidData_ShouldSaveAndCalculateTotalPrice() {
        AuditoriumReservationRequestDTO dto = new AuditoriumReservationRequestDTO();
        dto.setAuditoriumId(1L);
        dto.setGuestId(10L);
        dto.setStartTime(LocalDateTime.now().plusDays(1).withHour(9).withMinute(0));
        dto.setEndTime(LocalDateTime.now().plusDays(1).withHour(11).withMinute(0));
        dto.setEventType("Conferencia");

        when(auditoriumRepository.findById(1L)).thenReturn(Optional.of(sampleAuditorium));
        when(guestRepository.findById(10L)).thenReturn(Optional.of(sampleGuest));
        when(reservationRepository.existsOverlapping(any(Long.class), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(false);
        when(reservationRepository.save(any(AuditoriumReservation.class))).thenAnswer(inv -> inv.getArgument(0));

        var response = service.create(dto);

        assertNotNull(response);
        assertEquals("Salón Principal", response.getAuditoriumName());
        assertNotNull(response.getTotalPrice());
        // 2 horas * 50000 = 100000
        assertEquals(0, new BigDecimal("100000.00").compareTo(response.getTotalPrice()));
        verify(reservationRepository, times(1)).save(any(AuditoriumReservation.class));
    }

    @Test
    void create_WithOverlappingTime_ShouldThrowIllegalArgumentException() {
        AuditoriumReservationRequestDTO dto = new AuditoriumReservationRequestDTO();
        dto.setAuditoriumId(1L);
        dto.setGuestId(10L);
        dto.setStartTime(LocalDateTime.now().plusDays(1).withHour(9).withMinute(0));
        dto.setEndTime(LocalDateTime.now().plusDays(1).withHour(11).withMinute(0));
        dto.setEventType("Conferencia");

        when(auditoriumRepository.findById(1L)).thenReturn(Optional.of(sampleAuditorium));
        when(guestRepository.findById(10L)).thenReturn(Optional.of(sampleGuest));
        when(reservationRepository.existsOverlapping(any(Long.class), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.create(dto));
        assertTrue(ex.getMessage().toLowerCase().contains("reservado") || ex.getMessage().toLowerCase().contains("solap"));
        verify(reservationRepository, never()).save(any(AuditoriumReservation.class));
    }

    @Test
    void create_WithInvalidTimeRange_ShouldThrowIllegalArgumentException() {
        AuditoriumReservationRequestDTO dto = new AuditoriumReservationRequestDTO();
        dto.setAuditoriumId(1L);
        dto.setGuestId(10L);
        dto.setStartTime(LocalDateTime.now().plusDays(1).withHour(11).withMinute(0));
        dto.setEndTime(LocalDateTime.now().plusDays(1).withHour(9).withMinute(0));
        dto.setEventType("Conferencia");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.create(dto));
        assertTrue(ex.getMessage().toLowerCase().contains("fin") || ex.getMessage().toLowerCase().contains("posterior"));
        verify(reservationRepository, never()).save(any(AuditoriumReservation.class));
    }

    @Test
    void cancel_ShouldSetStatusCancelled() {
        AuditoriumReservation reservation = new AuditoriumReservation();
        reservation.setId(5L);
        reservation.setStatus("RESERVADA");
        reservation.setAuditorium(sampleAuditorium);
        reservation.setGuest(sampleGuest);

        when(reservationRepository.findById(5L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(any(AuditoriumReservation.class))).thenAnswer(inv -> inv.getArgument(0));

        var response = service.cancel(5L);

        assertEquals("CANCELADA", response.getStatus());
    }

    @Test
    void startUse_ShouldSetStatusEnUso() {
        AuditoriumReservation reservation = new AuditoriumReservation();
        reservation.setId(5L);
        reservation.setStatus("RESERVADA");
        reservation.setAuditorium(sampleAuditorium);
        reservation.setGuest(sampleGuest);

        when(reservationRepository.findById(5L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(any(AuditoriumReservation.class))).thenAnswer(inv -> inv.getArgument(0));

        var response = service.startUse(5L);

        assertEquals("EN_USO", response.getStatus());
    }

    @Test
    void complete_OnReservedStatus_ShouldThrowIllegalArgumentException() {
        AuditoriumReservation reservation = new AuditoriumReservation();
        reservation.setId(5L);
        reservation.setStatus("RESERVADA");
        reservation.setAuditorium(sampleAuditorium);
        reservation.setGuest(sampleGuest);

        when(reservationRepository.findById(5L)).thenReturn(Optional.of(reservation));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.complete(5L));
        assertEquals("Solo reservas en estado EN_USO pueden completarse.", ex.getMessage());
        verify(reservationRepository, never()).save(any(AuditoriumReservation.class));
    }
}