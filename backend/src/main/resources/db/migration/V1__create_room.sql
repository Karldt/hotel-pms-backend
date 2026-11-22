-- Migración V1: creación de la tabla rooms (habitaciones del hotel)
-- Módulo: Habitaciones (PMS)

CREATE TABLE rooms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE COMMENT 'Número de habitación (ej: 101, 205)',
    room_type VARCHAR(50) NOT NULL COMMENT 'Tipo: INDIVIDUAL, DOBLE, SUITE, FAMILIAR',
    floor INT NOT NULL COMMENT 'Piso donde se ubica',
    capacity INT NOT NULL DEFAULT 2 COMMENT 'Capacidad máxima de personas',
    price_per_night DECIMAL(12,2) NOT NULL COMMENT 'Precio por noche',
    status ENUM('DISPONIBLE', 'OCUPADA', 'LIMPIEZA', 'MANTENIMIENTO') NOT NULL DEFAULT 'DISPONIBLE' COMMENT 'Estado de la habitación',
    description TEXT NULL COMMENT 'Descripción opcional de la habitación',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
