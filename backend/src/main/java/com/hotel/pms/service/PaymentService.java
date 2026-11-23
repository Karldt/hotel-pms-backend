package com.hotel.pms.service;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Payment;
import com.hotel.pms.model.PaymentMethod;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
        Optional<Folio> optionalFolio = folioRepository.findById(folioId);
        if (optionalFolio.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el folio con id: " + folioId);
        }

        Folio folio = optionalFolio.get();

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

        Payment saved = paymentRepository.save(payment);

        folio.setTotalPaid(totalPaid.add(amount));
        folioRepository.save(folio);

        return saved;
    }
}
