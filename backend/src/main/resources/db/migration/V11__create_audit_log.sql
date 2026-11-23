-- Migración V11: creación de la tabla audit_logs (log de auditoría)
-- Módulo: Log de Auditoría (PMS)

CREATE TABLE audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    `timestamp` TIMESTAMP NOT NULL COMMENT 'Fecha y hora del evento',
    user_name VARCHAR(150) NULL COMMENT 'Usuario que realizó la acción',
    action VARCHAR(50) NOT NULL COMMENT 'Tipo de acción: CREATE, UPDATE, DELETE, etc.',
    entity_name VARCHAR(100) NULL COMMENT 'Entidad afectada',
    details TEXT NULL COMMENT 'Datos antes/después del cambio (JSON)',
    ip_address VARCHAR(50) NULL COMMENT 'Dirección IP',
    module VARCHAR(100) NULL COMMENT 'Módulo: Front Desk, Restaurant, etc.',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;