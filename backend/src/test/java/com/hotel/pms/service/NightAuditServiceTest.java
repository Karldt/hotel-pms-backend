package com.hotel.pms.service;

import com.hotel.pms.dto.NightAuditReportDTO;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.NightAuditLogRepository;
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
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NightAuditServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private FolioRepository folioRepository;

    @Mock
    private ChargeRepository chargeRepository;

    @Mock
    private NightAuditLogRepository auditLogRepository;

    @Mock
    private ReservationService reservationService;

    @Mock
    private FolioService folioService;

    @InjectMocks
    private NightAuditService service;

    private Room sampleRoom;
    private Reservation inHouseReservation;

    @BeforeEach
    void setUp() {
        sampleRoom = new Room();
        sampleRoom.setId(1L);
        sampleRoom.setRoomNumber("101");
        sampleRoom.setPricePerNight(new BigDecimal("150000.00"));
        sampleRoom.setStatus(Room.RoomStatus.OCUPADA);

        inHouseReservation = new Reservation();
        inHouseReservation.setId(1L);
        inHouseReservation.setRoom(sampleRoom);
        inHouseReservation.setStatus("EN_CURSO");
        inHouseReservation.setCheckInDate(LocalDate.now());
        inHouseReservation.setCheckOutDate(LocalDate.now().plusDays(2));
    }

    @Test
    void runNightAudit_WithInHouse_ShouldPostRoomCharge() {
        when(auditLogRepository.findByAuditDate(any(LocalDate.class))).thenReturn(Optional.empty());
        when(reservationRepository.findByStatus("EN_CURSO")).thenReturn(List.of(inHouseReservation));
        when(reservationRepository.findByStatusAndCheckInDate("CONFIRMADA", LocalDate.now())).thenReturn(List.of());
        when(reservationRepository.findAll()).thenReturn(List.of(inHouseReservation));

        Folio folio = new Folio();
        folio.setId(1L);
        folio.setTotalAmount(BigDecimal.ZERO);
        folio.setStatus("ABIERTO");
        when(folioService.getOrCreateFolio(1L)).thenReturn(folio);
        when(chargeRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        when(folioRepository.save(any(Folio.class))).thenAnswer(inv -> inv.getArgument(0));
        when(roomRepository.findByStatus(Room.RoomStatus.LIMPIEZA)).thenReturn(List.of());
        when(auditLogRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        NightAuditReportDTO report = service.runNightAudit(LocalDate.now());

        assertNotNull(report);
        assertEquals(1, report.getInHouseCount());
        assertTrue(report.getRoomChargesPosted().compareTo(BigDecimal.ZERO) > 0);
        verify(chargeRepository, times(1)).save(any());
    }

    @Test
    void runNightAudit_WithNoShow_ShouldProcessAndFreeRoom() {
        Reservation noShowRes = new Reservation();
        noShowRes.setId(2L);
        noShowRes.setRoom(sampleRoom);
        noShowRes.setStatus("CONFIRMADA");
        noShowRes.setCheckInDate(LocalDate.now());
        noShowRes.setCheckOutDate(LocalDate.now().plusDays(2));

        when(auditLogRepository.findByAuditDate(any(LocalDate.class))).thenReturn(Optional.empty());
        when(reservationRepository.findByStatus("EN_CURSO")).thenReturn(List.of());
        when(reservationRepository.findByStatusAndCheckInDate("CONFIRMADA", LocalDate.now())).thenReturn(List.of(noShowRes));
        when(reservationRepository.findAll()).thenReturn(List.of(noShowRes));
        when(reservationService.processNoShow(2L)).thenReturn(new BigDecimal("178500.00"));
        when(roomRepository.findByStatus(Room.RoomStatus.LIMPIEZA)).thenReturn(List.of());
        when(auditLogRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        NightAuditReportDTO report = service.runNightAudit(LocalDate.now());

        assertEquals(1, report.getNoShowCount());
        verify(reservationService, times(1)).processNoShow(2L);
    }

    @Test
    void runNightAudit_ShouldResetCleaningRooms() {
        Room cleaningRoom = new Room();
        cleaningRoom.setId(2L);
        cleaningRoom.setStatus(Room.RoomStatus.LIMPIEZA);

        when(auditLogRepository.findByAuditDate(any(LocalDate.class))).thenReturn(Optional.empty());
        when(reservationRepository.findByStatus("EN_CURSO")).thenReturn(List.of());
        when(reservationRepository.findByStatusAndCheckInDate("CONFIRMADA", LocalDate.now())).thenReturn(List.of());
        when(reservationRepository.findAll()).thenReturn(List.of());
        when(roomRepository.findByStatus(Room.RoomStatus.LIMPIEZA)).thenReturn(List.of(cleaningRoom));
        when(roomRepository.save(any(Room.class))).thenAnswer(inv -> inv.getArgument(0));
        when(auditLogRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        NightAuditReportDTO report = service.runNightAudit(LocalDate.now());

        assertEquals(1, report.getRoomsReset());
        assertEquals(Room.RoomStatus.DISPONIBLE, cleaningRoom.getStatus());
    }

    @Test
    void runNightAudit_AlreadyExecuted_ShouldThrow() {
        when(auditLogRepository.findByAuditDate(any(LocalDate.class))).thenReturn(Optional.of(new com.hotel.pms.model.NightAuditLog()));

        assertThrows(IllegalArgumentException.class, () -> service.runNightAudit(LocalDate.now()));
        verify(reservationRepository, never()).findByStatus("EN_CURSO");
    }

    @Test
    void runNightAudit_NoInHouse_ShouldNotPostCharges() {
        when(auditLogRepository.findByAuditDate(any(LocalDate.class))).thenReturn(Optional.empty());
        when(reservationRepository.findByStatus("EN_CURSO")).thenReturn(List.of());
        when(reservationRepository.findByStatusAndCheckInDate("CONFIRMADA", LocalDate.now())).thenReturn(List.of());
        when(reservationRepository.findAll()).thenReturn(List.of());
        when(roomRepository.findByStatus(Room.RoomStatus.LIMPIEZA)).thenReturn(List.of());
        when(auditLogRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        NightAuditReportDTO report = service.runNightAudit(LocalDate.now());

        assertEquals(0, report.getInHouseCount());
        assertEquals(0, report.getRoomChargesPosted().compareTo(BigDecimal.ZERO));
        verify(chargeRepository, never()).save(any());
    }
}