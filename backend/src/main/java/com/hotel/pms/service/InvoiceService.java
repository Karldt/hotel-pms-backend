package com.hotel.pms.service;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Invoice;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.InvoiceRepository;
import com.hotel.pms.repository.ReservationRepository;
import com.hotel.pms.service.PdfService;
import com.hotel.pms.service.ReservationService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final FolioRepository folioRepository;
    private final PdfService pdfService;
    private final ReservationRepository reservationRepository;
    private final ReservationService reservationService;

    public InvoiceService(InvoiceRepository invoiceRepository, FolioRepository folioRepository,
                          PdfService pdfService, ReservationRepository reservationRepository,
                          ReservationService reservationService) {
        this.invoiceRepository = invoiceRepository;
        this.folioRepository = folioRepository;
        this.pdfService = pdfService;
        this.reservationRepository = reservationRepository;
        this.reservationService = reservationService;
    }

    public Invoice generateInvoice(Long folioId) {
        Optional<Folio> optionalFolio = folioRepository.findById(folioId);
        if (optionalFolio.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el folio con id: " + folioId);
        }

        Folio folio = optionalFolio.get();
        BigDecimal totalAmount = folio.getTotalAmount() != null ? folio.getTotalAmount() : BigDecimal.ZERO;

        BigDecimal subtotal = totalAmount.divide(new BigDecimal("1.19"), 2, RoundingMode.HALF_UP);
        BigDecimal ivaAmount = subtotal.multiply(new BigDecimal("0.19")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal icaAmount = subtotal.multiply(new BigDecimal("0.01")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal touristTaxAmount = subtotal.multiply(new BigDecimal("0.04")).setScale(2, RoundingMode.HALF_UP);

        Invoice invoice = new Invoice();
        invoice.setFolio(folio);
        invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
        invoice.setCuf(UUID.randomUUID().toString());
        invoice.setCufe(UUID.randomUUID().toString());
        invoice.setSubtotal(subtotal);
        invoice.setIvaAmount(ivaAmount);
        invoice.setIcaAmount(icaAmount);
        invoice.setTouristTaxAmount(touristTaxAmount);
        invoice.setTotalAmount(totalAmount);
        invoice.setIssueDate(LocalDateTime.now());
        invoice.setStatus("EMITIDA");

        Invoice saved = invoiceRepository.save(invoice);

        pdfService.generateInvoicePdf(saved);

        com.hotel.pms.model.Reservation reservationRef = folio.getReservation();
        if (reservationRef != null) {
            Optional<Reservation> optionalReservation = reservationRepository.findById(reservationRef.getId());
            if (optionalReservation.isPresent()) {
                Reservation reservation = optionalReservation.get();
                if (!"COMPLETADA".equalsIgnoreCase(reservation.getStatus())) {
                    reservationService.processCheckOut(reservation.getId());
                }
            }
        }

        return saved;
    }
}
