package com.hotel.pms.controller;

import com.hotel.pms.dto.InvoiceResponseDTO;
import com.hotel.pms.model.Invoice;
import com.hotel.pms.service.InvoiceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para gestión de facturas.
 */
@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    /**
     * Generar una factura para un folio.
     * POST /api/invoices/{folioId}
     */
    @PostMapping("/{folioId}")
    public ResponseEntity<InvoiceResponseDTO> generateInvoice(@PathVariable Long folioId) {
        Invoice saved = invoiceService.generateInvoice(folioId);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (Entity → DTO)
    // ═══════════════════════════════════════

    private InvoiceResponseDTO toResponseDTO(Invoice invoice) {
        Long folioId = invoice.getFolio() != null ? invoice.getFolio().getId() : null;
        return new InvoiceResponseDTO(
                invoice.getId(),
                folioId,
                invoice.getInvoiceNumber(),
                invoice.getCuf(),
                invoice.getCufe(),
                invoice.getSubtotal(),
                invoice.getIvaAmount(),
                invoice.getIcaAmount(),
                invoice.getTouristTaxAmount(),
                invoice.getTotalAmount(),
                invoice.getIssueDate(),
                invoice.getStatus()
        );
    }
}
