package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import gstbilling.util.DBConnection;

public class InvoiceItemViewDAO {

    public void displayInvoiceItems(int invoiceId) {

        String sql = "SELECT * FROM invoice_items WHERE invoice_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, invoiceId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n----- INVOICE ITEMS -----");

                while (rs.next()) {

                    System.out.println("Product ID: "
                            + rs.getInt("product_id"));

                    System.out.println("Quantity: "
                            + rs.getInt("quantity"));

                    System.out.println("Taxable Value: "
                            + rs.getDouble("taxable_value"));

                    System.out.println("CGST: "
                            + rs.getDouble("cgst"));

                    System.out.println("SGST: "
                            + rs.getDouble("sgst"));

                    System.out.println("IGST: "
                            + rs.getDouble("igst"));

                    System.out.println("Total Amount: "
                            + rs.getDouble("total_amount"));

                    System.out.println("------------------------");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error displaying invoice items!");
            e.printStackTrace();
        }
    }
}

