package com.hotel.pms.service;

import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Folio;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class ChargeService {

    private final ChargeRepository chargeRepository;
    private final FolioRepository folioRepository;

    public ChargeService(ChargeRepository chargeRepository, FolioRepository folioRepository) {
        this.chargeRepository = chargeRepository;
        this.folioRepository = folioRepository;
    }

    public Charge addCharge(Long folioId, Charge charge) {
        Optional<Folio> optionalFolio = folioRepository.findById(folioId);
        if (optionalFolio.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el folio con id: " + folioId);
        }

        Folio folio = optionalFolio.get();

        if (folio.getReservation() != null
                && "COMPLETADA".equalsIgnoreCase(folio.getReservation().getStatus())) {
            throw new IllegalArgumentException(
                    "No se puede postear un cargo a un huésped que ya se fue (reserva completada).");
        }

        charge.setFolio(folio);
        Charge savedCharge = chargeRepository.save(charge);

        BigDecimal chargeTotal = savedCharge.getAmount().add(
                savedCharge.getTaxAmount() != null ? savedCharge.getTaxAmount() : BigDecimal.ZERO);
        if (folio.getTotalAmount() == null) {
            folio.setTotalAmount(BigDecimal.ZERO);
        }
        folio.setTotalAmount(folio.getTotalAmount().add(chargeTotal));
        folioRepository.save(folio);

        return savedCharge;
    }
}
