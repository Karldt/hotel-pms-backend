package com.hotel.pms.controller;

import com.hotel.pms.dto.UserRequestDTO;
import com.hotel.pms.dto.UserResponseDTO;
import com.hotel.pms.model.User;
import com.hotel.pms.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para gestión de usuarios.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Crear un nuevo usuario.
     * POST /api/users
     */
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO request) {
        User user = toEntity(request);
        User saved = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (DTO ↔ Entity)
    // ═══════════════════════════════════════

    private UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getFullName(),
                user.getRole(),
                user.getIsActive()
        );
    }

    private User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setFullName(dto.getFullName());
        user.setRole(dto.getRole());
        return user;
    }
}
