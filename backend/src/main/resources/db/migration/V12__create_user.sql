-- Migración V12: creación de la tabla users (usuarios del sistema)
-- Módulo: Usuarios del Sistema (PMS)

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE COMMENT 'Nombre de usuario para login',
    password VARCHAR(255) NOT NULL COMMENT 'Contraseña encriptada',
    full_name VARCHAR(150) NULL COMMENT 'Nombre completo del usuario',
    role VARCHAR(50) NOT NULL COMMENT 'Rol: ADMIN, MANAGER, SUPERVISOR, RECEPCIONISTA, HOUSEKEEPING, MESERO, CAJERO',
    is_active TINYINT(1) NOT NULL DEFAULT 1 COMMENT '1 si está activo, 0 si está inactivo',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;