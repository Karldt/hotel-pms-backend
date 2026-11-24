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

import java.time.LocalDate;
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
        sampleReservation.setRoom(sampleRoom);
        sampleReservation.setCheckInDate(LocalDate.now().plusDays(1));
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(3));
        sampleReservation.setStatus("CONFIRMADA");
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
}
