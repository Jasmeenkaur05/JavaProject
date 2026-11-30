package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import gstbilling.util.DBConnection;

public class InvoiceViewDAO {

    public void displayAllInvoices() {

        String sql = "SELECT * FROM invoices";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n----- ALL INVOICES -----");

            while (rs.next()) {

                System.out.println("Invoice ID: "
                        + rs.getInt("invoice_id"));

                System.out.println("Customer ID: "
                        + rs.getInt("customer_id"));

                System.out.println("Invoice Date: "
                        + rs.getDate("invoice_date"));

                System.out.println("Taxable Amount: "
                        + rs.getDouble("taxable_amount"));

                System.out.println("Total Tax: "
                        + rs.getDouble("total_tax"));

                System.out.println("Grand Total: "
                        + rs.getDouble("grand_total"));

                System.out.println("Status: "
                        + rs.getString("status"));

                System.out.println("------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying invoices!");
            e.printStackTrace();
        }
    }
}



