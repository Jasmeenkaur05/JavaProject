package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import gstbilling.util.DBConnection;

public class InvoiceCorrectionDAO {

    public boolean createCorrection(
            int originalInvoiceId,
            int correctionInvoiceId) {

        String sql =
                "INSERT INTO invoices " +
                "(invoice_id, customer_id, invoice_date, " +
                "taxable_amount, total_tax, grand_total, " +
                "status, original_invoice_id, entry_type) " +
                "SELECT ?, customer_id, CURDATE(), " +
                "taxable_amount, total_tax, grand_total, " +
                "'ACTIVE', invoice_id, 'CORRECTION' " +
                "FROM invoices " +
                "WHERE invoice_id = ? AND status = 'CANCELLED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, correctionInvoiceId);
            ps.setInt(2, originalInvoiceId);

            int rowsInserted = ps.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println(
                        "Correction invoice created successfully!");
                return true;
            } else {
                System.out.println(
                        "Original cancelled invoice not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Correction creation failed!");
            e.printStackTrace();
            return false;
        }
    }
}

