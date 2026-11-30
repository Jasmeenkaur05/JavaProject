package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import gstbilling.util.DBConnection;

public class InvoiceCancellationDAO {

    public boolean cancelInvoice(int invoiceId) {

        String sql =
                "UPDATE invoices SET status = 'CANCELLED' " +
                "WHERE invoice_id = ? AND status = 'ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, invoiceId);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Invoice cancelled successfully!");
                return true;
            } else {
                System.out.println(
                        "Invoice not found or already cancelled!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Invoice cancellation failed!");
            e.printStackTrace();
            return false;
        }
    }
}

