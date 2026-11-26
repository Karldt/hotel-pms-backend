-- Migracion V16: metadatos de pago (tarjeta, banco, referencia, cheque)
-- Modulo: Pagos (PMS)
-- Nota: idempotente con INFORMATION_SCHEMA.

-- card_last4_digits
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'payments' AND COLUMN_NAME = 'card_last4_digits');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE payments ADD COLUMN card_last4_digits VARCHAR(4) NULL COMMENT ''Ultimos 4 digitos de la tarjeta''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- card_type
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'payments' AND COLUMN_NAME = 'card_type');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE payments ADD COLUMN card_type VARCHAR(20) NULL COMMENT ''Tipo de tarjeta: CREDITO/DEBITO''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- bank_name
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'payments' AND COLUMN_NAME = 'bank_name');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE payments ADD COLUMN bank_name VARCHAR(100) NULL COMMENT ''Banco emisor/receptor''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- reference_number
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'payments' AND COLUMN_NAME = 'reference_number');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE payments ADD COLUMN reference_number VARCHAR(100) NULL COMMENT ''Numero de referencia de transferencia''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- check_number
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'payments' AND COLUMN_NAME = 'check_number');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE payments ADD COLUMN check_number VARCHAR(50) NULL COMMENT ''Numero de cheque''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;