package com.hotel.pms.service;

import com.hotel.pms.model.AuditLog;
import com.hotel.pms.model.CashRegister;
import com.hotel.pms.model.Invoice;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Servicio para generar reportes en PDF.
 */
@Service
public class PdfService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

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

    public void generateAuditReportPdf(List<AuditLog> logs, LocalDateTime start, LocalDateTime end) {
        try {
            File directory = new File("reports");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = "reports/AuditReport_" + start.format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "_"
                    + end.format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".pdf";
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            document.add(new Paragraph("Hotel PMS Boutique - Reporte de Auditoría"));
            document.add(new Paragraph("Rango: " + start.format(FORMATTER) + " a " + end.format(FORMATTER)));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.addCell("Fecha");
            table.addCell("Usuario");
            table.addCell("Acción");
            table.addCell("Módulo");

            for (AuditLog log : logs) {
                table.addCell(log.getTimestamp() != null ? log.getTimestamp().format(FORMATTER) : "");
                table.addCell(log.getUserName() != null ? log.getUserName() : "");
                table.addCell(log.getAction() != null ? log.getAction() : "");
                table.addCell(log.getModule() != null ? log.getModule() : "");
            }

            document.add(table);
            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Error generando el PDF de auditoría: " + e.getMessage(), e);
        }
    }

    public void generateCashierReportPdf(List<CashRegister> cajas, LocalDateTime start, LocalDateTime end) {
        try {
            File directory = new File("reports");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = "reports/CashierReport_" + start.format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "_"
                    + end.format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".pdf";
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            document.add(new Paragraph("Hotel PMS Boutique - Reporte de Caja"));
            document.add(new Paragraph("Rango: " + start.format(FORMATTER) + " a " + end.format(FORMATTER)));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.addCell("Apertura");
            table.addCell("Cajero");
            table.addCell("Fondo Inicial");
            table.addCell("Estado");

            for (CashRegister caja : cajas) {
                table.addCell(caja.getOpeningDate() != null ? caja.getOpeningDate().format(FORMATTER) : "");
                table.addCell(caja.getUserName() != null ? caja.getUserName() : "");
                table.addCell(caja.getInitialFund() != null ? caja.getInitialFund().toString() : "0");
                table.addCell(caja.getStatus() != null ? caja.getStatus() : "");
            }

            document.add(table);
            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Error generando el PDF de caja: " + e.getMessage(), e);
        }
    }
}
