package com.hotel.pms.controller;

import com.hotel.pms.service.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para AuthController.
 */
@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthController authController;

    private AuthController.LoginRequest validRequest;
    private AuthController.LoginRequest invalidRequest;

    @BeforeEach
    void setUp() {
        validRequest = new AuthController.LoginRequest();
        validRequest.setUsername("admin");
        validRequest.setPassword("admin123");

        invalidRequest = new AuthController.LoginRequest();
        invalidRequest.setUsername("admin");
        invalidRequest.setPassword("wrong");
    }

    @Test
    void login_WithValidCredentials_ShouldReturn200AndToken() {
        // Arrange
        Authentication authentication = mock(Authentication.class);
        UserDetails userDetails = mock(UserDetails.class);
        when(authentication.getPrincipal()).thenReturn(userDetails);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        when(jwtService.generateToken(userDetails)).thenReturn("fake-jwt-token");

        // Act
        ResponseEntity<Map<String, String>> response = authController.login(validRequest);

        // Assert
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("fake-jwt-token", response.getBody().get("token"));
        verify(authenticationManager, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(jwtService, times(1)).generateToken(userDetails);
    }

    @Test
    void login_WithInvalidCredentials_ShouldThrowBadCredentialsException() {
        // Arrange
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Credenciales inválidas"));

        // Act & Assert
        // En la aplicación real, Spring Security mapea esta excepción a HTTP 401 Unauthorized.
        assertThrows(BadCredentialsException.class, () -> authController.login(invalidRequest));
        verify(jwtService, never()).generateToken(any(UserDetails.class));
    }
}
