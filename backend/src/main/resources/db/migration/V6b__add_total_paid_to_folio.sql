-- Migración V6b: agregar columna total_paid a la tabla folios
-- Módulo: Pagos / Folios (PMS)

ALTER TABLE folios
    ADD COLUMN total_paid DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Monto total pagado del folio';