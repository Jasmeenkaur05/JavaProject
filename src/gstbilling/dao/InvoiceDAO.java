
package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import gstbilling.model.Invoice;
import gstbilling.util.DBConnection;

public class InvoiceDAO {

    // Save invoice into database
    public boolean addInvoice(Invoice invoice) {

        String sql = "INSERT INTO invoices "
                + "(invoice_id, customer_id, invoice_date, "
                + "taxable_amount, total_tax, grand_total, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return false;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, invoice.getInvoiceId());
            ps.setInt(2, invoice.getCustomer().getCustomerId());
            ps.setDate(3, java.sql.Date.valueOf(
                    invoice.getInvoiceDate()));
            ps.setDouble(4, invoice.getTaxableAmount());
            ps.setDouble(5, invoice.getTotalTax());
            ps.setDouble(6, invoice.getGrandTotal());
            ps.setString(7, invoice.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Invoice saved successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error adding invoice!");
            e.printStackTrace();
        }

        return false;
    }
}
