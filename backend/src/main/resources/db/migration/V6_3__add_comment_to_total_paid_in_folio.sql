-- V6_3__add_comment_to_total_paid_in_folio.sql
-- Adds COMMENT to folios.total_paid column
-- Idempotent: only executes if column exists

SET @column_exists = (
    SELECT COUNT(*)
    FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'folios'
    AND COLUMN_NAME = 'total_paid'
);

SET @sql = IF(@column_exists > 0,
    'ALTER TABLE folios MODIFY COLUMN total_paid DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT ''Monto total pagado del folio''',
    'SELECT 1'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;