package com.hotel.pms.service;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Invoice;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.InvoiceRepository;
import com.hotel.pms.repository.ReservationRepository;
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
 * Tests unitarios para InvoiceService.
 */
@ExtendWith(MockitoExtension.class)
class InvoiceServiceTest {

    @Mock
    private InvoiceRepository invoiceRepository;

    @Mock
    private FolioRepository folioRepository;

    @Mock
    private PdfService pdfService;

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private ReservationService reservationService;

    @InjectMocks
    private InvoiceService invoiceService;

    private Folio sampleFolio;
    private Reservation sampleReservation;

    @BeforeEach
    void setUp() {
        sampleReservation = new Reservation();
        sampleReservation.setId(10L);
        sampleReservation.setStatus("EN_CURSO");

        sampleFolio = new Folio();
        sampleFolio.setId(1L);
        sampleFolio.setTotalAmount(new BigDecimal("119000.00"));
        sampleFolio.setReservation(sampleReservation);
    }

    @Test
    void generateInvoice_WithInProgressReservation_ShouldGeneratePdfAndAutoCheckOut() {
        // Arrange
        when(folioRepository.findById(1L)).thenReturn(Optional.of(sampleFolio));
        when(reservationRepository.findById(10L)).thenReturn(Optional.of(sampleReservation));
        when(invoiceRepository.save(any(Invoice.class))).thenAnswer(invocation -> invocation.getArgument(0));
        doNothing().when(pdfService).generateInvoicePdf(any(Invoice.class));
        doNothing().when(reservationService).processCheckOut(10L);

        // Act
        Invoice invoice = invoiceService.generateInvoice(1L);

        // Assert
        assertNotNull(invoice);
        assertEquals("EMITIDA", invoice.getStatus());
        assertEquals(0, new BigDecimal("100000.00").compareTo(invoice.getSubtotal()));
        assertEquals(0, new BigDecimal("19000.00").compareTo(invoice.getIvaAmount()));

        verify(pdfService, times(1)).generateInvoicePdf(any(Invoice.class));
        verify(reservationService, times(1)).processCheckOut(10L);
        verify(invoiceRepository, times(1)).save(any(Invoice.class));
    }
}
