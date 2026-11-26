package com.hotel.pms.service;

import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.repository.ReservationRepository;
import com.hotel.pms.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para ReservationService.
 */
@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private ChargeService chargeService;

    @Mock
    private FolioService folioService;

    @Mock
    private TraRecordService traRecordService;

    @InjectMocks
    private ReservationService reservationService;

    private Room sampleRoom;
    private Reservation sampleReservation;

    @BeforeEach
    void setUp() {
        sampleRoom = new Room();
        sampleRoom.setId(1L);
        sampleRoom.setRoomNumber("101");
        sampleRoom.setRoomType(Room.RoomType.INDIVIDUAL);
        sampleRoom.setFloor(1);
        sampleRoom.setCapacity(2);
        sampleRoom.setPricePerNight(new java.math.BigDecimal("150000.00"));
        sampleRoom.setStatus(Room.RoomStatus.DISPONIBLE);

        sampleReservation = new Reservation();
        sampleReservation.setId(1L);
        sampleReservation.setRoom(sampleRoom);
        sampleReservation.setCheckInDate(LocalDate.now().plusDays(1));
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(3));
        sampleReservation.setStatus("CONFIRMADA");
        sampleReservation.setTotalPrice(new java.math.BigDecimal("300000.00"));
        sampleReservation.setRateType("FLEXIBLE");
    }

    @Test
    void createReservation_WithValidFutureDates_ShouldSaveWithoutChangingRoomStatus() {
        // Arrange
        when(reservationRepository.existsOverlapping(any(Long.class), any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(false);
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);

        // Act
        Reservation saved = reservationService.createReservation(sampleReservation);

        // Assert
        assertNotNull(saved);
        assertEquals(Room.RoomStatus.DISPONIBLE, sampleRoom.getStatus());
        verify(reservationRepository, times(1)).existsOverlapping(eq(1L), any(LocalDate.class), any(LocalDate.class));
        verify(reservationRepository, times(1)).save(sampleReservation);
        verify(roomRepository, never()).save(any(Room.class));
    }

    @Test
    void createReservation_WithPastCheckInDate_ShouldThrowIllegalArgumentException() {
        // Arrange
        sampleReservation.setCheckInDate(LocalDate.now().minusDays(1));

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            reservationService.createReservation(sampleReservation);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("pasado") || ex.getMessage().toLowerCase().contains("pasada"));
        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    @Test
    void createReservation_WithOverlappingDates_ShouldThrowIllegalArgumentException() {
        // Arrange
        when(reservationRepository.existsOverlapping(any(Long.class), any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(true);

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            reservationService.createReservation(sampleReservation);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("ocupada"));
        verify(reservationRepository, never()).save(any(Reservation.class));
        verify(roomRepository, never()).save(any(Room.class));
    }

    @Test
    void processCheckOut_ExistingReservation_ShouldCompleteAndSetRoomCleaning() {
        // Arrange
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(sampleReservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);

        // Act
        reservationService.processCheckOut(1L);

        // Assert
        assertEquals("COMPLETADA", sampleReservation.getStatus());
        assertEquals(Room.RoomStatus.LIMPIEZA, sampleRoom.getStatus());
        verify(reservationRepository, times(1)).findById(1L);
        verify(reservationRepository, times(1)).save(sampleReservation);
        verify(roomRepository, times(1)).save(sampleRoom);
    }

    @Test
    void cancelReservation_FlexibleMoreThan48h_ShouldNoPenalty() {
        sampleReservation.setCheckInDate(LocalDate.now().plusDays(5));
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(7));
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(sampleReservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);

        BigDecimal penalty = reservationService.cancelReservation(1L, LocalDateTime.now());

        assertEquals(0, penalty.compareTo(BigDecimal.ZERO));
        assertEquals("CANCELADA", sampleReservation.getStatus());
    }

    @Test
    void cancelReservation_FlexibleLessThan24h_ShouldOneNightPenalty() {
        // check-in mañana: menos de 24h
        sampleReservation.setCheckInDate(LocalDate.now().plusDays(1));
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(3));
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(sampleReservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);
        // folio no existe -> getOrCreateFolio abre folio
        com.hotel.pms.model.Folio f = new com.hotel.pms.model.Folio();
        f.setId(99L);
        f.setTotalAmount(BigDecimal.ZERO);
        f.setStatus("ABIERTO");
        f.setReservation(sampleReservation);
        when(folioService.getOrCreateFolio(1L)).thenReturn(f);
        when(chargeService.addCharge(any(Long.class), any(com.hotel.pms.model.Charge.class)))
                .thenAnswer(inv -> inv.getArgument(1));

        BigDecimal penalty = reservationService.cancelReservation(1L, LocalDateTime.now());

        assertTrue(penalty.compareTo(BigDecimal.ZERO) > 0);
        assertEquals("CANCELADA", sampleReservation.getStatus());
    }

    @Test
    void processNoShow_ShouldSetStatusAndPenalty() {
        sampleReservation.setStatus("CONFIRMADA");
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(sampleReservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);
        com.hotel.pms.model.Folio f = new com.hotel.pms.model.Folio();
        f.setId(99L);
        f.setTotalAmount(BigDecimal.ZERO);
        f.setStatus("ABIERTO");
        f.setReservation(sampleReservation);
        when(folioService.getOrCreateFolio(1L)).thenReturn(f);
        when(chargeService.addCharge(any(Long.class), any(com.hotel.pms.model.Charge.class)))
                .thenAnswer(inv -> inv.getArgument(1));

        BigDecimal penalty = reservationService.processNoShow(1L);

        assertTrue(penalty.compareTo(BigDecimal.ZERO) > 0);
        assertEquals("NO_SHOW", sampleReservation.getStatus());
        assertEquals(Room.RoomStatus.DISPONIBLE, sampleRoom.getStatus());
    }

    @Test
    void processEarlyDeparture_WithoutNotice_ShouldOneNightPenalty() {
        sampleReservation.setStatus("EN_CURSO");
        sampleReservation.setCheckInDate(LocalDate.now());
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(3));
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(sampleReservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);
        com.hotel.pms.model.Folio f = new com.hotel.pms.model.Folio();
        f.setId(99L);
        f.setTotalAmount(BigDecimal.ZERO);
        f.setStatus("ABIERTO");
        f.setReservation(sampleReservation);
        when(folioService.getOrCreateFolio(1L)).thenReturn(f);
        when(chargeService.addCharge(any(Long.class), any(com.hotel.pms.model.Charge.class)))
                .thenAnswer(inv -> inv.getArgument(1));

        BigDecimal penalty = reservationService.processEarlyDeparture(1L, LocalDate.now().plusDays(1), false);

        assertTrue(penalty.compareTo(BigDecimal.ZERO) > 0);
        assertEquals("COMPLETADA", sampleReservation.getStatus());
        assertEquals(Room.RoomStatus.LIMPIEZA, sampleRoom.getStatus());
    }

    @Test
    void processEarlyDeparture_WithNotice_Flexible_ShouldNoPenalty() {
        sampleReservation.setStatus("EN_CURSO");
        sampleReservation.setRateType("FLEXIBLE");
        sampleReservation.setCheckInDate(LocalDate.now());
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(3));
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(sampleReservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(sampleReservation);
        when(roomRepository.save(any(Room.class))).thenReturn(sampleRoom);

        BigDecimal penalty = reservationService.processEarlyDeparture(1L, LocalDate.now().plusDays(1), true);

        assertEquals(0, penalty.compareTo(BigDecimal.ZERO));
        assertEquals("COMPLETADA", sampleReservation.getStatus());
    }
}
