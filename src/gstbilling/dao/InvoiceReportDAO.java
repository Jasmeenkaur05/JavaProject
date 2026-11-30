package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import gstbilling.util.DBConnection;

public class InvoiceReportDAO {

    public void generateReport(int invoiceId) {

        String invoiceSQL =
                "SELECT * FROM invoices WHERE invoice_id = ?";

        String itemSQL =
                "SELECT p.product_name, ii.quantity, " +
                "ii.taxable_value, ii.cgst, ii.sgst, " +
                "ii.igst, ii.total_amount " +
                "FROM invoice_items ii " +
                "JOIN products p ON ii.product_id = p.product_id " +
                "WHERE ii.invoice_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement invoicePS =
                     con.prepareStatement(invoiceSQL);
             PreparedStatement itemPS =
                     con.prepareStatement(itemSQL)) {

            invoicePS.setInt(1, invoiceId);

            try (ResultSet invoiceRS =
                         invoicePS.executeQuery()) {

                if (!invoiceRS.next()) {
                    System.out.println("Invoice not found!");
                    return;
                }

                System.out.println("\n========== GST INVOICE ==========");
                System.out.println("Invoice ID: " +
                        invoiceRS.getInt("invoice_id"));
                System.out.println("Date: " +
                        invoiceRS.getDate("invoice_date"));
                System.out.println("Customer ID: " +
                        invoiceRS.getInt("customer_id"));

                System.out.println("\n----- PRODUCT DETAILS -----");

                itemPS.setInt(1, invoiceId);

                try (ResultSet itemRS =
                             itemPS.executeQuery()) {

                    while (itemRS.next()) {

                        System.out.println("Product: " +
                                itemRS.getString("product_name"));

                        System.out.println("Quantity: " +
                                itemRS.getInt("quantity"));

                        System.out.println("Taxable Value: " +
                                itemRS.getDouble("taxable_value"));

                        System.out.println("CGST: " +
                                itemRS.getDouble("cgst"));

                        System.out.println("SGST: " +
                                itemRS.getDouble("sgst"));

                        System.out.println("IGST: " +
                                itemRS.getDouble("igst"));

                        System.out.println("Total: " +
                                itemRS.getDouble("total_amount"));

                        System.out.println("----------------------------");
                    }
                }

                System.out.println("\nTaxable Amount: " +
                        invoiceRS.getDouble("taxable_amount"));

                System.out.println("Total GST: " +
                        invoiceRS.getDouble("total_tax"));

                System.out.println("Grand Total: " +
                        invoiceRS.getDouble("grand_total"));

                System.out.println("Status: " +
                        invoiceRS.getString("status"));

                System.out.println("=================================");
            }

        } catch (SQLException e) {
            System.out.println("Report generation failed!");
            e.printStackTrace();
        }
    }
}


