package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import gstbilling.model.Product;
import gstbilling.util.DBConnection;

public class ProductDAO {

    // Add product to database
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products "
                + "(product_name, price, gst_rate, quantity_available) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setDouble(2, product.getPrice());
            ps.setDouble(3, product.getGstRate());
            ps.setInt(4, product.getQuantityAvailable());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error adding product!");
            e.printStackTrace();
            return false;
        }
    }
}

