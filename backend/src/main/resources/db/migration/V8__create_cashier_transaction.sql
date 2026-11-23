-- Migración V8: creación de la tabla cashier_transactions (movimientos de caja)
-- Módulo: Caja y Tesorería (PMS)

CREATE TABLE cashier_transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cash_register_id BIGINT NOT NULL COMMENT 'Caja/turno al que pertenece el movimiento',
    transaction_type VARCHAR(20) NOT NULL COMMENT 'Tipo: INGRESO, EGRESO, DEVOLUCION',
    amount DECIMAL(12,2) NOT NULL COMMENT 'Monto del movimiento',
    description VARCHAR(255) NULL COMMENT 'Descripción del movimiento',
    transaction_date TIMESTAMP NOT NULL COMMENT 'Fecha y hora del movimiento',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_cashier_transaction_register FOREIGN KEY (cash_register_id) REFERENCES cash_registers(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;