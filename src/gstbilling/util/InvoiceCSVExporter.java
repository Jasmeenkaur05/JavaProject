package gstbilling.util;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InvoiceCSVExporter {

    public void exportInvoice(int invoiceId) {

        String sql =
                "SELECT i.invoice_id, i.invoice_date, " +
                "i.customer_id, p.product_name, " +
                "ii.quantity, ii.taxable_value, " +
                "ii.cgst, ii.sgst, ii.igst, " +
                "ii.total_amount, i.total_tax, " +
                "i.grand_total, i.status " +
                "FROM invoices i " +
                "JOIN invoice_items ii ON i.invoice_id = ii.invoice_id " +
                "JOIN products p ON ii.product_id = p.product_id " +
                "WHERE i.invoice_id = ?";

        String fileName = "Invoice_" + invoiceId + ".csv";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, invoiceId);

            try (ResultSet rs = ps.executeQuery();
                 FileWriter writer = new FileWriter(fileName)) {

                writer.append("Invoice ID,Date,Customer ID,Product,");
                writer.append("Quantity,Taxable Value,CGST,SGST,IGST,");
                writer.append("Item Total,Total GST,Grand Total,Status\n");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    writer.append(String.valueOf(rs.getInt("invoice_id"))).append(",");
                    writer.append(rs.getDate("invoice_date").toString()).append(",");
                    writer.append(String.valueOf(rs.getInt("customer_id"))).append(",");
                    writer.append(rs.getString("product_name")).append(",");
                    writer.append(String.valueOf(rs.getInt("quantity"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("taxable_value"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("cgst"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("sgst"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("igst"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("total_amount"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("total_tax"))).append(",");
                    writer.append(String.valueOf(rs.getDouble("grand_total"))).append(",");
                    writer.append(rs.getString("status")).append("\n");
                }

                if (found) {
                    System.out.println("CSV file exported successfully!");
                    System.out.println("File name: " + fileName);
                } else {
                    System.out.println("Invoice not found!");
                }

            }

        } catch (SQLException | IOException e) {
            System.out.println("CSV export failed!");
            e.printStackTrace();
        }
    }
}
