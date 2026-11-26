package com.hotel.pms.service;

import com.hotel.pms.dto.PaymentRequestDTO;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Payment;
import com.hotel.pms.model.PaymentMethod;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final FolioRepository folioRepository;

    public PaymentService(PaymentRepository paymentRepository, FolioRepository folioRepository) {
        this.paymentRepository = paymentRepository;
        this.folioRepository = folioRepository;
    }

    public Payment registerPayment(Long folioId, BigDecimal amount, PaymentMethod paymentMethod) {
        return registerPayment(folioId, amount, paymentMethod, null, null, null, null, null);
    }

    public Payment registerPayment(Long folioId, BigDecimal amount, PaymentMethod paymentMethod,
                                  String cardLast4Digits, String cardType, String bankName,
                                  String referenceNumber, String checkNumber) {
        Optional<Folio> optionalFolio = folioRepository.findById(folioId);
        if (optionalFolio.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el folio con id: " + folioId);
        }

        Folio folio = optionalFolio.get();

        if (!"ABIERTO".equalsIgnoreCase(folio.getStatus())) {
            throw new IllegalArgumentException("No se puede registrar un pago en un folio cerrado.");
        }

        BigDecimal totalAmount = folio.getTotalAmount() != null ? folio.getTotalAmount() : BigDecimal.ZERO;
        BigDecimal totalPaid = folio.getTotalPaid() != null ? folio.getTotalPaid() : BigDecimal.ZERO;
        BigDecimal pending = totalAmount.subtract(totalPaid);

        if (amount.compareTo(pending) > 0) {
            throw new IllegalArgumentException(
                    "El monto del pago (" + amount + ") supera el saldo pendiente (" + pending + ").");
        }

        Payment payment = new Payment();
        payment.setFolio(folio);
        payment.setAmount(amount);
        payment.setPaymentMethod(paymentMethod.name());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setCardLast4Digits(cardLast4Digits);
        payment.setCardType(cardType);
        payment.setBankName(bankName);
        payment.setReferenceNumber(referenceNumber);
        payment.setCheckNumber(checkNumber);

        Payment saved = paymentRepository.save(payment);

        folio.setTotalPaid(totalPaid.add(amount));
        folioRepository.save(folio);

        return saved;
    }

    @Transactional
    public List<Payment> registerMixedPayment(Long folioId, List<PaymentRequestDTO> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("Debe incluir al menos un pago.");
        }

        Optional<Folio> optionalFolio = folioRepository.findById(folioId);
        if (optionalFolio.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el folio con id: " + folioId);
        }

        Folio folio = optionalFolio.get();

        if (!"ABIERTO".equalsIgnoreCase(folio.getStatus())) {
            throw new IllegalArgumentException("No se puede registrar un pago en un folio cerrado.");
        }

        BigDecimal totalAmount = folio.getTotalAmount() != null ? folio.getTotalAmount() : BigDecimal.ZERO;
        BigDecimal totalPaid = folio.getTotalPaid() != null ? folio.getTotalPaid() : BigDecimal.ZERO;
        BigDecimal pending = totalAmount.subtract(totalPaid);

        BigDecimal requestedTotal = BigDecimal.ZERO;
        for (PaymentRequestDTO line : lines) {
            if (line.getAmount() == null || line.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("El monto de cada pago debe ser mayor a cero.");
            }
            if (line.getPaymentMethod() == null) {
                throw new IllegalArgumentException("El método de pago es obligatorio.");
            }
            requestedTotal = requestedTotal.add(line.getAmount());
        }

        if (requestedTotal.compareTo(pending) > 0) {
            throw new IllegalArgumentException(
                    "El total del pago mixto (" + requestedTotal + ") supera el saldo pendiente (" + pending + ").");
        }

        List<Payment> savedPayments = new ArrayList<>();
        for (PaymentRequestDTO line : lines) {
            Payment payment = new Payment();
            payment.setFolio(folio);
            payment.setAmount(line.getAmount());
            payment.setPaymentMethod(line.getPaymentMethod().name());
            payment.setPaymentDate(LocalDateTime.now());
            payment.setCardLast4Digits(line.getCardLast4Digits());
            payment.setCardType(line.getCardType());
            payment.setBankName(line.getBankName());
            payment.setReferenceNumber(line.getReferenceNumber());
            payment.setCheckNumber(line.getCheckNumber());
            savedPayments.add(paymentRepository.save(payment));
        }

        folio.setTotalPaid(totalPaid.add(requestedTotal));
        folioRepository.save(folio);

        return savedPayments;
    }
}