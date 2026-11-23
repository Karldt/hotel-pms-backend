package com.hotel.pms.service;

import com.hotel.pms.model.Guest;
import com.hotel.pms.repository.GuestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para GuestService.
 * Verifica la lógica de negocio de gestión de huéspedes.
 */
@ExtendWith(MockitoExtension.class)
class GuestServiceTest {

    @Mock
    private GuestRepository guestRepository;

    @InjectMocks
    private GuestService guestService;

    private Guest adultGuest;
    private Guest minorGuestWithAuth;
    private Guest minorGuestWithoutAuth;

    @BeforeEach
    void setUp() {
        // Huésped adulto (mayor de 18 años)
        adultGuest = new Guest();
        adultGuest.setDocumentType(Guest.DocumentType.CEDULA_CIUDADANIA);
        adultGuest.setDocumentNumber("1234567890");
        adultGuest.setFullName("Juan Pérez");
        adultGuest.setNationality("Colombiana");
        adultGuest.setEmail("juan@example.com");
        adultGuest.setPhone("3001234567");
        adultGuest.setBirthDate(LocalDate.now().minusYears(30));
        adultGuest.setIsMinor(false);

        // Huésped menor con autorización completa
        minorGuestWithAuth = new Guest();
        minorGuestWithAuth.setDocumentType(Guest.DocumentType.TARJETA_IDENTIDAD);
        minorGuestWithAuth.setDocumentNumber("9876543210");
        minorGuestWithAuth.setFullName("María López");
        minorGuestWithAuth.setNationality("Colombiana");
        minorGuestWithAuth.setEmail("maria@example.com");
        minorGuestWithAuth.setPhone("3009876543");
        minorGuestWithAuth.setBirthDate(LocalDate.now().minusYears(15));
        minorGuestWithAuth.setIsMinor(true);
        minorGuestWithAuth.setAdultCompanionName("Carlos López");
        minorGuestWithAuth.setAdultCompanionDocument("1122334455");
        minorGuestWithAuth.setAuthorizationType(Guest.AuthorizationType.CON_AMBOS_PADRES);
        minorGuestWithAuth.setAuthorizationDocumentUrl("https://example.com/auth.pdf");

        // Huésped menor SIN autorización
        minorGuestWithoutAuth = new Guest();
        minorGuestWithoutAuth.setDocumentType(Guest.DocumentType.TARJETA_IDENTIDAD);
        minorGuestWithoutAuth.setDocumentNumber("5555555555");
        minorGuestWithoutAuth.setFullName("Pedro Gómez");
        minorGuestWithoutAuth.setNationality("Colombiana");
        minorGuestWithoutAuth.setEmail("pedro@example.com");
        minorGuestWithoutAuth.setPhone("3005555555");
        minorGuestWithoutAuth.setBirthDate(LocalDate.now().minusYears(12));
        minorGuestWithoutAuth.setIsMinor(true);
        minorGuestWithoutAuth.setAdultCompanionName(null);
        minorGuestWithoutAuth.setAdultCompanionDocument(null);
        minorGuestWithoutAuth.setAuthorizationDocumentUrl(null);
    }

    @Test
    void saveGuest_Adult_ShouldSaveSuccessfully() {
        // Arrange
        when(guestRepository.save(any(Guest.class))).thenReturn(adultGuest);

        // Act
        Guest saved = guestService.saveGuest(adultGuest);

        // Assert
        assertNotNull(saved);
        assertEquals("Juan Pérez", saved.getFullName());
        verify(guestRepository, times(1)).save(adultGuest);
    }

    @Test
    void saveGuest_MinorWithAuthorization_ShouldSaveSuccessfully() {
        // Arrange
        when(guestRepository.save(any(Guest.class))).thenReturn(minorGuestWithAuth);

        // Act
        Guest saved = guestService.saveGuest(minorGuestWithAuth);

        // Assert
        assertNotNull(saved);
        assertEquals("María López", saved.getFullName());
        assertTrue(Boolean.TRUE.equals(saved.getIsMinor()));
        verify(guestRepository, times(1)).save(minorGuestWithAuth);
    }

    @Test
    void saveGuest_MinorWithoutAuthorization_ShouldThrowIllegalArgumentException() {
        // Arrange
        // (sin mock de save, no debería llegar a persistir)

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            guestService.saveGuest(minorGuestWithoutAuth);
        });

        assertTrue(exception.getMessage().contains("No se puede registrar al menor"));
        verify(guestRepository, never()).save(any(Guest.class));
    }
}
