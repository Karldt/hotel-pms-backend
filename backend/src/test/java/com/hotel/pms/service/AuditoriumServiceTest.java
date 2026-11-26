package com.hotel.pms.service;

import com.hotel.pms.dto.AuditoriumRequestDTO;
import com.hotel.pms.dto.AuditoriumResponseDTO;
import com.hotel.pms.model.Auditorium;
import com.hotel.pms.repository.AuditoriumRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para AuditoriumService.
 * Verifica la lógica de negocio de gestión de auditorios.
 */
@ExtendWith(MockitoExtension.class)
class AuditoriumServiceTest {

    @Mock
    private AuditoriumRepository auditoriumRepository;

    @InjectMocks
    private AuditoriumService auditoriumService;

    private Auditorium sampleAuditorium;

    @BeforeEach
    void setUp() {
        // Configuración inicial antes de cada test
        sampleAuditorium = new Auditorium();
        sampleAuditorium.setId(1L);
        sampleAuditorium.setName("Salón Principal");
        sampleAuditorium.setCapacity(200);
        sampleAuditorium.setPricePerHour(new BigDecimal("50000.00"));
        sampleAuditorium.setStatus(Auditorium.AuditoriumStatus.DISPONIBLE);
        sampleAuditorium.setDescription("Auditorio principal del hotel");
    }

    @Test
    void getAll_ShouldReturnListOfAuditoriums() {
        // Arrange
        when(auditoriumRepository.findAll()).thenReturn(Arrays.asList(sampleAuditorium));

        // Act
        List<AuditoriumResponseDTO> auditoriums = auditoriumService.getAll();

        // Assert
        assertNotNull(auditoriums);
        assertEquals(1, auditoriums.size());
        assertEquals("Salón Principal", auditoriums.get(0).getName());
        verify(auditoriumRepository, times(1)).findAll();
    }

    @Test
    void getById_WhenAuditoriumExists_ShouldReturnAuditorium() {
        // Arrange
        when(auditoriumRepository.findById(1L)).thenReturn(Optional.of(sampleAuditorium));

        // Act
        AuditoriumResponseDTO found = auditoriumService.getById(1L);

        // Assert
        assertNotNull(found);
        assertEquals("Salón Principal", found.getName());
        verify(auditoriumRepository, times(1)).findById(1L);
    }

    @Test
    void getById_WhenAuditoriumDoesNotExist_ShouldThrowException() {
        // Arrange
        when(auditoriumRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            auditoriumService.getById(99L);
        });

        assertEquals("Auditorio no encontrado con id: 99", exception.getMessage());
        verify(auditoriumRepository, times(1)).findById(99L);
    }

    @Test
    void create_ShouldSaveAndReturnAuditorium() {
        // Arrange
        AuditoriumRequestDTO request = new AuditoriumRequestDTO(
                "Salón Principal", 200, new BigDecimal("50000.00"),
                Auditorium.AuditoriumStatus.DISPONIBLE, "Auditorio principal del hotel"
        );
        when(auditoriumRepository.save(any(Auditorium.class))).thenReturn(sampleAuditorium);

        // Act
        AuditoriumResponseDTO created = auditoriumService.create(request);

        // Assert
        assertNotNull(created);
        assertEquals("Salón Principal", created.getName());
        verify(auditoriumRepository, times(1)).save(any(Auditorium.class));
    }

    @Test
    void update_WhenAuditoriumExists_ShouldUpdateAndReturnAuditorium() {
        // Arrange
        AuditoriumRequestDTO request = new AuditoriumRequestDTO(
                "Salón Principal Actualizado", 250, new BigDecimal("60000.00"),
                Auditorium.AuditoriumStatus.RESERVADO, "Descripción actualizada"
        );
        when(auditoriumRepository.findById(1L)).thenReturn(Optional.of(sampleAuditorium));
        when(auditoriumRepository.save(any(Auditorium.class))).thenReturn(sampleAuditorium);

        // Act
        AuditoriumResponseDTO updated = auditoriumService.update(1L, request);

        // Assert
        assertNotNull(updated);
        verify(auditoriumRepository, times(1)).findById(1L);
        verify(auditoriumRepository, times(1)).save(any(Auditorium.class));
    }

    @Test
    void update_WhenAuditoriumDoesNotExist_ShouldThrowException() {
        // Arrange
        AuditoriumRequestDTO request = new AuditoriumRequestDTO(
                "Salón Principal", 200, new BigDecimal("50000.00"),
                Auditorium.AuditoriumStatus.DISPONIBLE, "Descripción"
        );
        when(auditoriumRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            auditoriumService.update(99L, request);
        });

        assertEquals("Auditorio no encontrado con id: 99", exception.getMessage());
        verify(auditoriumRepository, times(1)).findById(99L);
        verify(auditoriumRepository, never()).save(any(Auditorium.class));
    }

    @Test
    void delete_WhenAuditoriumExists_ShouldDeleteAuditorium() {
        // Arrange
        when(auditoriumRepository.existsById(1L)).thenReturn(true);
        doNothing().when(auditoriumRepository).deleteById(1L);

        // Act
        auditoriumService.delete(1L);

        // Assert
        verify(auditoriumRepository, times(1)).existsById(1L);
        verify(auditoriumRepository, times(1)).deleteById(1L);
    }

    @Test
    void delete_WhenAuditoriumDoesNotExist_ShouldThrowException() {
        // Arrange
        when(auditoriumRepository.existsById(99L)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            auditoriumService.delete(99L);
        });

        assertEquals("Auditorio no encontrado con id: 99", exception.getMessage());
        verify(auditoriumRepository, times(1)).existsById(99L);
        verify(auditoriumRepository, never()).deleteById(anyLong());
    }
}