package gstbilling.util;

public class InvoiceCSVTest {

    public static void main(String[] args) {

        InvoiceCSVExporter exporter = new InvoiceCSVExporter();

        exporter.exportInvoice(1001);
    }
}