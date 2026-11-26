package com.hotel.pms.service;

import com.hotel.pms.dto.AuditoriumRequestDTO;
import com.hotel.pms.dto.AuditoriumResponseDTO;
import com.hotel.pms.model.Auditorium;
import com.hotel.pms.repository.AuditoriumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditoriumService {

    private final AuditoriumRepository auditoriumRepository;

    public AuditoriumService(AuditoriumRepository auditoriumRepository) {
        this.auditoriumRepository = auditoriumRepository;
    }

    public List<AuditoriumResponseDTO> getAll() {
        return auditoriumRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public AuditoriumResponseDTO getById(Long id) {
        Auditorium auditorium = auditoriumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auditorio no encontrado con id: " + id));
        return toResponseDTO(auditorium);
    }

    public AuditoriumResponseDTO create(AuditoriumRequestDTO dto) {
        Auditorium auditorium = toEntity(dto);
        Auditorium saved = auditoriumRepository.save(auditorium);
        return toResponseDTO(saved);
    }

    public AuditoriumResponseDTO update(Long id, AuditoriumRequestDTO dto) {
        Auditorium auditorium = auditoriumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auditorio no encontrado con id: " + id));

        auditorium.setName(dto.getName());
        auditorium.setCapacity(dto.getCapacity());
        auditorium.setPricePerHour(dto.getPricePerHour());
        auditorium.setStatus(dto.getStatus());
        auditorium.setDescription(dto.getDescription());

        Auditorium updated = auditoriumRepository.save(auditorium);
        return toResponseDTO(updated);
    }

    public void delete(Long id) {
        if (!auditoriumRepository.existsById(id)) {
            throw new RuntimeException("Auditorio no encontrado con id: " + id);
        }
        auditoriumRepository.deleteById(id);
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (DTO ↔ Entity)
    // ═══════════════════════════════════════

    private AuditoriumResponseDTO toResponseDTO(Auditorium auditorium) {
        return new AuditoriumResponseDTO(
                auditorium.getId(),
                auditorium.getName(),
                auditorium.getCapacity(),
                auditorium.getPricePerHour(),
                auditorium.getStatus(),
                auditorium.getDescription(),
                auditorium.getCreatedAt(),
                auditorium.getUpdatedAt()
        );
    }

    private Auditorium toEntity(AuditoriumRequestDTO dto) {
        Auditorium auditorium = new Auditorium();
        auditorium.setName(dto.getName());
        auditorium.setCapacity(dto.getCapacity());
        auditorium.setPricePerHour(dto.getPricePerHour());
        auditorium.setStatus(dto.getStatus());
        auditorium.setDescription(dto.getDescription());
        return auditorium;
    }
}