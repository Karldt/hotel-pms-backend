-- Migración V13: creación de la tabla auditoriums (salón de eventos del hotel)
-- Módulo: Auditorio (PMS)

CREATE TABLE IF NOT EXISTS auditoriums (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE COMMENT 'Nombre del auditorio (ej: Salón Principal, Auditorio Norte)',
    capacity INT NOT NULL COMMENT 'Capacidad máxima de personas',
    price_per_hour DECIMAL(12,2) NOT NULL COMMENT 'Precio por hora de alquiler',
    status ENUM('DISPONIBLE', 'RESERVADO', 'EN_USO', 'MANTENIMIENTO') NOT NULL DEFAULT 'DISPONIBLE' COMMENT 'Estado del auditorio',
    description TEXT NULL COMMENT 'Descripción opcional del auditorio',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;