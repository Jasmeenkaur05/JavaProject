package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import gstbilling.util.DBConnection;

public class GSTSummaryDAO {

    public void displayGSTSummary() {

        String sql =
                "SELECT p.gst_rate, " +
                "SUM(ii.taxable_value) AS total_sales, " +
                "SUM(ii.tax_amount) AS total_gst " +
                "FROM invoice_items ii " +
                "JOIN products p ON ii.product_id = p.product_id " +
                "JOIN invoices i ON ii.invoice_id = i.invoice_id " +
                "WHERE i.status = 'ACTIVE' " +
                "GROUP BY p.gst_rate " +
                "ORDER BY p.gst_rate";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== GST-WISE SALES SUMMARY =====");

            while (rs.next()) {

                System.out.println("GST Rate: "
                        + rs.getDouble("gst_rate") + "%");

                System.out.println("Taxable Sales: ₹"
                        + rs.getDouble("total_sales"));

                System.out.println("Total GST: ₹"
                        + rs.getDouble("total_gst"));

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("GST summary generation failed!");
            e.printStackTrace();
        }
    }
}

