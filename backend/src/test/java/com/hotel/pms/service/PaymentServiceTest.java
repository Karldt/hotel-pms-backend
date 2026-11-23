package com.hotel.pms.service;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Payment;
import com.hotel.pms.model.PaymentMethod;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.PaymentRepository;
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
 * Tests unitarios para PaymentService.
 */
@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private FolioRepository folioRepository;

    @InjectMocks
    private PaymentService paymentService;

    private Folio sampleFolio;

    @BeforeEach
    void setUp() {
        sampleFolio = new Folio();
        sampleFolio.setId(1L);
        sampleFolio.setTotalAmount(new BigDecimal("100000.00"));
        sampleFolio.setTotalPaid(BigDecimal.ZERO);
        sampleFolio.setStatus("ABIERTO");
    }

    @Test
    void registerPayment_PartialPayment_ShouldSavePaymentAndUpdateTotalPaid() {
        // Arrange
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));
        when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(folioRepository.save(any(Folio.class))).thenReturn(sampleFolio);

        // Act
        Payment saved = paymentService.registerPayment(1L, new BigDecimal("50000.00"), PaymentMethod.NEQUI);

        // Assert
        assertNotNull(saved);
        assertEquals(new BigDecimal("50000.00"), sampleFolio.getTotalPaid());
        verify(paymentRepository, times(1)).save(any(Payment.class));
        verify(folioRepository, times(1)).save(sampleFolio);
    }

    @Test
    void registerPayment_ExcessivePayment_ShouldThrowIllegalArgumentException() {
        // Arrange
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            paymentService.registerPayment(1L, new BigDecimal("120000.00"), PaymentMethod.CASH);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("saldo") || ex.getMessage().toLowerCase().contains("supera"));
        verify(paymentRepository, never()).save(any(Payment.class));
    }
}
