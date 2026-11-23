-- Migracion V6_1: agregar columna total_paid a la tabla folios (idempotente)
-- Modulo: Pagos / Folios (PMS)
-- Nota: MySQL no soporta "ADD COLUMN IF NOT EXISTS"; se usa bloque condicional.

SET @col_exists = (
    SELECT COUNT(*)
    FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE()
      AND TABLE_NAME = 'folios'
      AND COLUMN_NAME = 'total_paid'
);

SET @sql = IF(
    @col_exists = 0,
    'ALTER TABLE folios ADD COLUMN total_paid DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT ''Monto total pagado del folio''',
    'SELECT 1'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;