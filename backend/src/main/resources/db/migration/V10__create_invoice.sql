-- Migración V10: creación de la tabla invoices (facturación electrónica DIAN)
-- Módulo: Facturación Electrónica (PMS)

CREATE TABLE invoices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    folio_id BIGINT NOT NULL COMMENT 'Folio facturado',
    invoice_number VARCHAR(50) NOT NULL UNIQUE COMMENT 'Número de factura',
    cuf VARCHAR(255) NULL COMMENT 'Código Único de Factura (CUF)',
    cufe VARCHAR(255) NULL COMMENT 'Código Único de Factura Electrónica (CUFE)',
    subtotal DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Subtotal antes de impuestos',
    iva_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Monto de IVA (19%)',
    ica_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Monto de ICA',
    tourist_tax_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Impuesto de turismo',
    total_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Total a pagar',
    issue_date TIMESTAMP NOT NULL COMMENT 'Fecha y hora de emisión',
    status VARCHAR(20) NOT NULL DEFAULT 'EMITIDA' COMMENT 'Estado: EMITIDA, ANULADA',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_invoice_folio FOREIGN KEY (folio_id) REFERENCES folios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;