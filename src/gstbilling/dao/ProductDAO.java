
package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import gstbilling.model.Product;
import gstbilling.util.DBConnection;

public class ProductDAO {

    // Add product to database
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products "
                + "(product_name, price, gst_rate, quantity_available) "
                + "VALUES (?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return false;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setDouble(2, product.getPrice());
            ps.setDouble(3, product.getGstRate());
            ps.setInt(4, product.getQuantityAvailable());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product added successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error adding product!");
            e.printStackTrace();
        }

        return false;
    }

    // Display all products
    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return products;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Product product = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getDouble("price"),
                        rs.getDouble("gst_rate"),
                        rs.getInt("quantity_available")
                );

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching products!");
            e.printStackTrace();
        }

        return products;
    }

    // Update product price
    public boolean updateProductPrice(int productId, double newPrice) {

        if (newPrice <= 0) {
            System.out.println("Price must be greater than zero!");
            return false;
        }

        String sql = "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setDouble(1, newPrice);
                ps.setInt(2, productId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating product price!");
            e.printStackTrace();
            return false;
        }
    }

    // Update available stock quantity
    public boolean updateStock(int productId, int quantity) {

        if (quantity < 0) {
            System.out.println("Stock cannot be negative!");
            return false;
        }

        String sql = "UPDATE products "
                + "SET quantity_available = ? WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, quantity);
                ps.setInt(2, productId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating stock!");
            e.printStackTrace();
            return false;
        }
    }
}
