
package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import gstbilling.model.Invoice;
import gstbilling.model.InvoiceItem;
import gstbilling.util.DBConnection;

public class InvoiceItemDAO {

    // Save invoice items into database
    public boolean addInvoiceItems(Invoice invoice) {

        String sql = "INSERT INTO invoice_items "
                + "(invoice_id, product_id, quantity, taxable_value, "
                + "cgst, sgst, igst, tax_amount, total_amount) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return false;
        }

        try (con) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                for (InvoiceItem item : invoice.getItems()) {

                    ps.setInt(1, invoice.getInvoiceId());
                    ps.setInt(2, item.getProduct().getProductId());
                    ps.setInt(3, item.getQuantity());
                    ps.setDouble(4, item.getTaxableValue());
                    ps.setDouble(5, item.getCgst());
                    ps.setDouble(6, item.getSgst());
                    ps.setDouble(7, item.getIgst());
                    ps.setDouble(8, item.getTaxAmount());
                    ps.setDouble(9, item.getTotalAmount());

                    ps.addBatch();
                }

                ps.executeBatch();
                con.commit();

                System.out.println("Invoice items saved successfully!");
                return true;

            } catch (SQLException e) {

                con.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Error adding invoice items!");
            e.printStackTrace();
            return false;
        }
    }
}
