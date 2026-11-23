-- Migración V6_2: asegurar capacidad de la columna payment_method para nuevos métodos (BRE-B, PIX)
-- Módulo: Pagos (PMS)

ALTER TABLE payments
    MODIFY COLUMN payment_method VARCHAR(50) NOT NULL COMMENT 'Medio de pago: CASH, CARD, PSE, NEQUI, DAVIPLATA, BRE_B, PIX, etc.';