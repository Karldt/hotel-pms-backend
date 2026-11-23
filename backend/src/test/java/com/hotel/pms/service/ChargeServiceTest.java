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
}
