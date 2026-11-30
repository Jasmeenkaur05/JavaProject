package gstbilling.util;

import gstbilling.dao.InvoiceReportDAO;

public class InvoiceReportTest {

    public static void main(String[] args) {

        InvoiceReportDAO report = new InvoiceReportDAO();

        report.generateReport(1001);
    }
}