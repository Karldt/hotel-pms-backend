package com.hotel.pms.service;

import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para ChargeService.
 */
@ExtendWith(MockitoExtension.class)
class ChargeServiceTest {

    @Mock
    private ChargeRepository chargeRepository;

    @Mock
    private FolioRepository folioRepository;

    @InjectMocks
    private ChargeService chargeService;

    private Folio sampleFolio;
    private Reservation inProgressReservation;
    private Reservation completedReservation;
    private Charge sampleCharge;

    @BeforeEach
    void setUp() {
        inProgressReservation = new Reservation();
        inProgressReservation.setStatus("EN_CURSO");

        completedReservation = new Reservation();
        completedReservation.setStatus("COMPLETADA");

        sampleFolio = new Folio();
        sampleFolio.setId(1L);
        sampleFolio.setTotalAmount(BigDecimal.ZERO);
        sampleFolio.setStatus("ABIERTO");
        sampleFolio.setReservation(inProgressReservation);

        sampleCharge = new Charge();
        sampleCharge.setDescription("Consumo minibar");
        sampleCharge.setAmount(new BigDecimal("100.00"));
        sampleCharge.setTaxAmount(new BigDecimal("19.00"));
        sampleCharge.setOutlet("ROOM");
        sampleCharge.setEmployeeName("Recepcionista");
    }

    @Test
    void addCharge_WithInProgressReservation_ShouldSaveChargeAndUpdateFolioTotal() {
        // Arrange
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));
        when(chargeRepository.save(any(Charge.class))).thenReturn(sampleCharge);
        when(folioRepository.save(any(Folio.class))).thenReturn(sampleFolio);

        // Act
        Charge saved = chargeService.addCharge(1L, sampleCharge);

        // Assert
        assertNotNull(saved);
        assertEquals(new BigDecimal("119.00"), sampleFolio.getTotalAmount());
        verify(chargeRepository, times(1)).save(sampleCharge);
        verify(folioRepository, times(1)).save(sampleFolio);
    }

    @Test
    void addCharge_WithCompletedReservation_ShouldThrowIllegalArgumentException() {
        // Arrange
        sampleFolio.setReservation(completedReservation);
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            chargeService.addCharge(1L, sampleCharge);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("cargo") || ex.getMessage().toLowerCase().contains("huésped"));
        verify(chargeRepository, never()).save(any(Charge.class));
        verify(folioRepository, never()).save(any(Folio.class));
    }

    @Test
    void addCharge_WithClosedFolio_ShouldThrowIllegalArgumentException() {
        sampleFolio.setStatus("CERRADO");
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            chargeService.addCharge(1L, sampleCharge);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("cerrado") || ex.getMessage().toLowerCase().contains("folio"));
        verify(chargeRepository, never()).save(any(Charge.class));
        verify(folioRepository, never()).save(any(Folio.class));
    }

    @Test
    void addCharge_WithAssignedGuest_ShouldSaveChargeWithGuest() {
        sampleCharge.setAssignedGuestId(5L);
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));
        when(chargeRepository.save(any(Charge.class))).thenReturn(sampleCharge);
        when(folioRepository.save(any(Folio.class))).thenReturn(sampleFolio);

        Charge saved = chargeService.addCharge(1L, sampleCharge);

        assertNotNull(saved);
        assertEquals(5L, saved.getAssignedGuestId());
        verify(chargeRepository, times(1)).save(sampleCharge);
    }

    @Test
    void splitCharge_WithValidParts_ShouldReplaceOriginalAndCreateNCharges() {
        Charge original = new Charge();
        original.setId(10L);
        original.setFolio(sampleFolio);
        original.setDescription("Consumo minibar");
        original.setAmount(new BigDecimal("100.00"));
        original.setTaxAmount(new BigDecimal("19.00"));
        original.setOutlet("ROOM");
        original.setEmployeeName("Recepcionista");

        when(chargeRepository.findById(10L)).thenReturn(Optional.of(original));
        Charge part1 = new Charge();
        part1.setId(11L);
        part1.setAmount(new BigDecimal("50.00"));
        part1.setTaxAmount(new BigDecimal("9.50"));
        Charge part2 = new Charge();
        part2.setId(12L);
        part2.setAmount(new BigDecimal("50.00"));
        part2.setTaxAmount(new BigDecimal("9.50"));
        when(chargeRepository.save(any(Charge.class))).thenReturn(part1).thenReturn(part2);
        when(chargeRepository.findByFolioId(1L)).thenReturn(List.of(part1, part2));
        when(folioRepository.save(any(Folio.class))).thenReturn(sampleFolio);

        com.hotel.pms.dto.ChargeSplitRequestDTO.Part p1 =
                new com.hotel.pms.dto.ChargeSplitRequestDTO.Part(1L, new BigDecimal("50.00"), new BigDecimal("9.50"));
        com.hotel.pms.dto.ChargeSplitRequestDTO.Part p2 =
                new com.hotel.pms.dto.ChargeSplitRequestDTO.Part(2L, new BigDecimal("50.00"), new BigDecimal("9.50"));

        List<Charge> created = chargeService.splitCharge(10L, List.of(p1, p2));

        assertNotNull(created);
        assertEquals(2, created.size());
        verify(chargeRepository, times(1)).delete(original);
        verify(chargeRepository, times(2)).save(any(Charge.class));
    }

    @Test
    void splitCharge_WithMismatchedTotal_ShouldThrowIllegalArgumentException() {
        Charge original = new Charge();
        original.setId(10L);
        original.setFolio(sampleFolio);
        original.setAmount(new BigDecimal("100.00"));
        original.setTaxAmount(new BigDecimal("19.00"));

        when(chargeRepository.findById(10L)).thenReturn(Optional.of(original));

        com.hotel.pms.dto.ChargeSplitRequestDTO.Part p1 =
                new com.hotel.pms.dto.ChargeSplitRequestDTO.Part(1L, new BigDecimal("30.00"), new BigDecimal("5.70"));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            chargeService.splitCharge(10L, List.of(p1));
        });
        assertTrue(ex.getMessage().toLowerCase().contains("suma") || ex.getMessage().toLowerCase().contains("coincide"));
        verify(chargeRepository, never()).delete(any(Charge.class));
    }
}
