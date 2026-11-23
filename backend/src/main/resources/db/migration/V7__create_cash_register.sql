-- Migración V7: creación de la tabla cash_registers (cajas/turnos de caja)
-- Módulo: Caja y Tesorería (PMS)

CREATE TABLE cash_registers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(150) NOT NULL COMMENT 'Cajero responsable del turno',
    initial_fund DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Fondo inicial de la caja',
    opening_date TIMESTAMP NOT NULL COMMENT 'Fecha y hora de apertura',
    closing_date TIMESTAMP NULL COMMENT 'Fecha y hora de cierre',
    theoretical_balance DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Saldo teórico al cierre',
    physical_balance DECIMAL(12,2) NULL COMMENT 'Saldo físico contado al cierre',
    difference DECIMAL(12,2) NULL COMMENT 'Diferencia (faltante/sobrante)',
    status VARCHAR(20) NOT NULL DEFAULT 'ABIERTA' COMMENT 'Estado: ABIERTA, CERRADA',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;