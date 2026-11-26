package com.hotel.pms.service;

import com.hotel.pms.dto.ChargeSplitRequestDTO;
import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Folio;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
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

        if (!"ABIERTO".equalsIgnoreCase(folio.getStatus())) {
            throw new IllegalArgumentException("No se puede postear un cargo a un folio cerrado.");
        }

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

    @Transactional
    public List<Charge> splitCharge(Long chargeId, List<ChargeSplitRequestDTO.Part> parts) {
        if (parts == null || parts.isEmpty()) {
            throw new IllegalArgumentException("Las partes del split son obligatorias.");
        }

        Optional<Charge> optionalCharge = chargeRepository.findById(chargeId);
        if (optionalCharge.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el cargo con id: " + chargeId);
        }

        Charge original = optionalCharge.get();
        Folio folio = original.getFolio();

        if (!"ABIERTO".equalsIgnoreCase(folio.getStatus())) {
            throw new IllegalArgumentException("No se puede dividir un cargo de un folio cerrado.");
        }

        BigDecimal originalTotal = original.getAmount().add(
                original.getTaxAmount() != null ? original.getTaxAmount() : BigDecimal.ZERO);

        BigDecimal partsTotal = BigDecimal.ZERO;
        for (ChargeSplitRequestDTO.Part part : parts) {
            BigDecimal partAmount = part.getAmount() != null ? part.getAmount() : BigDecimal.ZERO;
            BigDecimal partTax = part.getTaxAmount() != null ? part.getTaxAmount() : BigDecimal.ZERO;
            partsTotal = partsTotal.add(partAmount).add(partTax);
        }

        if (partsTotal.compareTo(originalTotal) != 0) {
            throw new IllegalArgumentException("La suma de las partes no coincide con el total del cargo original.");
        }

        // Eliminar cargo original
        chargeRepository.delete(original);
        chargeRepository.flush();

        // Crear cargos nuevos
        List<Charge> created = new ArrayList<>();
        for (ChargeSplitRequestDTO.Part part : parts) {
            Charge newCharge = new Charge();
            newCharge.setFolio(folio);
            newCharge.setDescription(original.getDescription());
            newCharge.setAmount(part.getAmount() != null ? part.getAmount() : BigDecimal.ZERO);
            newCharge.setTaxAmount(part.getTaxAmount() != null ? part.getTaxAmount() : BigDecimal.ZERO);
            newCharge.setOutlet(original.getOutlet());
            newCharge.setEmployeeName(original.getEmployeeName());
            newCharge.setAssignedGuestId(part.getGuestId());
            Charge saved = chargeRepository.save(newCharge);
            created.add(saved);
        }

        // Recalcular total del folio desde cero
        List<Charge> allCharges = chargeRepository.findByFolioId(folio.getId());
        BigDecimal newTotal = BigDecimal.ZERO;
        for (Charge c : allCharges) {
            newTotal = newTotal.add(c.getAmount());
            if (c.getTaxAmount() != null) {
                newTotal = newTotal.add(c.getTaxAmount());
            }
        }
        folio.setTotalAmount(newTotal);
        folioRepository.save(folio);

        return created;
    }
}