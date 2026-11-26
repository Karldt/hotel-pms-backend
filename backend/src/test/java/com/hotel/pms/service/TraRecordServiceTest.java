package com.hotel.pms.service;

import com.hotel.pms.model.Guest;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.model.TraRecord;
import com.hotel.pms.repository.TraRecordRepository;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TraRecordServiceTest {

    @Mock
    private TraRecordRepository traRecordRepository;

    @InjectMocks
    private TraRecordService traRecordService;

    private Room sampleRoom;
    private Guest colombianAdult;
    private Guest foreignMinor;
    private Reservation sampleReservation;

    @BeforeEach
    void setUp() {
        sampleRoom = new Room();
        sampleRoom.setId(1L);
        sampleRoom.setPricePerNight(new java.math.BigDecimal("150000.00"));

        colombianAdult = new Guest();
        colombianAdult.setId(10L);
        colombianAdult.setDocumentType(Guest.DocumentType.CEDULA_CIUDADANIA);
        colombianAdult.setDocumentNumber("1234567890");
        colombianAdult.setFullName("Juan Perez");
        colombianAdult.setNationality("Colombia");
        colombianAdult.setBirthDate(LocalDate.now().minusYears(30));
        colombianAdult.setIsMinor(false);

        foreignMinor = new Guest();
        foreignMinor.setId(11L);
        foreignMinor.setDocumentType(Guest.DocumentType.PASAPORTE);
        foreignMinor.setDocumentNumber("AB123456");
        foreignMinor.setFullName("John Doe");
        foreignMinor.setNationality("Estados Unidos");
        foreignMinor.setBirthDate(LocalDate.now().minusYears(10));
        foreignMinor.setIsMinor(true);
        foreignMinor.setAdultCompanionName("Jane Doe");
        foreignMinor.setAdultCompanionDocument("CD987654");

        sampleReservation = new Reservation();
        sampleReservation.setId(1L);
        sampleReservation.setRoom(sampleRoom);
        sampleReservation.setGuest(colombianAdult);
        sampleReservation.setCheckInDate(LocalDate.now().plusDays(1));
        sampleReservation.setCheckOutDate(LocalDate.now().plusDays(3));
        sampleReservation.setStatus("CONFIRMADA");
    }

    @Test
    void generateTraRecord_ForColombianAdult_ShouldCreateWithIsForeignFalse() {
        when(traRecordRepository.save(any(TraRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        TraRecord record = traRecordService.generateTraRecord(sampleReservation);

        assertNotNull(record);
        assertEquals("Colombia", record.getNationality());
        assertFalse(record.getIsForeign());
        assertFalse(record.getTravelsWithAdult());
        assertEquals("PENDIENTE", record.getStatus());
        verify(traRecordRepository, times(1)).save(any(TraRecord.class));
    }

    @Test
    void generateTraRecord_ForForeignMinor_ShouldSetIsForeignTrueAndTravelsWithAdult() {
        sampleReservation.setGuest(foreignMinor);
        when(traRecordRepository.save(any(TraRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        TraRecord record = traRecordService.generateTraRecord(sampleReservation);

        assertNotNull(record);
        assertTrue(record.getIsForeign());
        assertEquals("Estados Unidos", record.getCountryOfOrigin());
        assertTrue(record.getIsMinor());
        assertTrue(record.getTravelsWithAdult());
        assertEquals("Jane Doe", record.getAdultCompanionName());
        assertEquals("CD987654", record.getAdultCompanionDocument());
        verify(traRecordRepository, times(1)).save(any(TraRecord.class));
    }

    @Test
    void generateTraRecord_WithNullReservation_ShouldThrow() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            traRecordService.generateTraRecord(null);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("reserva") || ex.getMessage().toLowerCase().contains("huésped"));
        verify(traRecordRepository, never()).save(any(TraRecord.class));
    }

    @Test
    void getTraRecordByReservation_ShouldReturnOptional() {
        TraRecord record = new TraRecord();
        record.setId(5L);
        when(traRecordRepository.findByReservationId(1L)).thenReturn(Optional.of(record));

        Optional<TraRecord> result = traRecordService.getTraRecordByReservation(1L);

        assertTrue(result.isPresent());
        assertEquals(5L, result.get().getId());
    }
}