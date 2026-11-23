package com.hotel.pms.service;

import com.hotel.pms.model.Invoice;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;

/**
 * Servicio para generar facturas en PDF.
 */
@Service
public class PdfService {

    public void generateInvoicePdf(Invoice invoice) {
        try {
            File directory = new File("invoices");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = "invoices/Factura_" + invoice.getInvoiceNumber() + ".pdf";
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            document.add(new Paragraph("Hotel PMS Boutique"));
            document.add(new Paragraph("Factura: " + invoice.getInvoiceNumber()));
            document.add(new Paragraph("CUF: " + invoice.getCuf()));
            document.add(new Paragraph("CUFE: " + invoice.getCufe()));
            document.add(new Paragraph("Subtotal: " + invoice.getSubtotal()));
            document.add(new Paragraph("IVA: " + invoice.getIvaAmount()));
            document.add(new Paragraph("ICA: " + invoice.getIcaAmount()));
            document.add(new Paragraph("Impuesto de Turismo: " + invoice.getTouristTaxAmount()));
            document.add(new Paragraph("Total: " + invoice.getTotalAmount()));

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Error generando el PDF de la factura: " + e.getMessage(), e);
        }
    }
}
