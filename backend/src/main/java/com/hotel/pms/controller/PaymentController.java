package com.hotel.pms.controller;

import com.hotel.pms.dto.MixedPaymentRequestDTO;
import com.hotel.pms.dto.PaymentRequestDTO;
import com.hotel.pms.dto.PaymentResponseDTO;
import com.hotel.pms.model.Payment;
import com.hotel.pms.model.PaymentMethod;
import com.hotel.pms.service.PaymentService;

import java.util.List;
import java.util.stream.Collectors;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para gestión de pagos.
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * Registrar un pago a un folio.
     * POST /api/payments/{folioId}
     */
    @PostMapping("/{folioId}")
    public ResponseEntity<PaymentResponseDTO> registerPayment(@PathVariable Long folioId,
                                                             @Valid @RequestBody PaymentRequestDTO request) {
        Payment saved = paymentService.registerPayment(folioId, request.getAmount(), request.getPaymentMethod(),
                request.getCardLast4Digits(), request.getCardType(), request.getBankName(),
                request.getReferenceNumber(), request.getCheckNumber());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    /**
     * Registrar un pago mixto (varios medios de pago) a un folio.
     * POST /api/payments/{folioId}/mixed
     */
    @PostMapping("/{folioId}/mixed")
    public ResponseEntity<List<PaymentResponseDTO>> registerMixedPayment(@PathVariable Long folioId,
                                                                         @Valid @RequestBody MixedPaymentRequestDTO request) {
        List<Payment> saved = paymentService.registerMixedPayment(folioId, request.getPayments());
        List<PaymentResponseDTO> response = saved.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (Entity → DTO)
    // ═══════════════════════════════════════

    private PaymentResponseDTO toResponseDTO(Payment payment) {
        Long folioId = payment.getFolio() != null ? payment.getFolio().getId() : null;
        PaymentMethod method = payment.getPaymentMethod() != null
                ? PaymentMethod.valueOf(payment.getPaymentMethod()) : null;
        return new PaymentResponseDTO(
                payment.getId(),
                folioId,
                payment.getAmount(),
                method,
                payment.getPaymentDate(),
                payment.getCardLast4Digits(),
                payment.getCardType(),
                payment.getBankName(),
                payment.getReferenceNumber(),
                payment.getCheckNumber()
        );
    }
}
