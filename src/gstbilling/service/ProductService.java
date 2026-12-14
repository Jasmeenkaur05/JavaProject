
package gstbilling.service;

import java.util.ArrayList;

import gstbilling.dao.ProductDAO;
import gstbilling.model.Product;

public class ProductService {

    private ProductDAO productDAO = new ProductDAO();

    // Add product to database
    public void addProduct(Product product) {

        boolean result = productDAO.addProduct(product);

        if (result) {
            System.out.println("Product saved successfully!");
        } else {
            System.out.println("Product saving failed!");
        }
    }

    // Search product by ID
    public Product getProduct(int productId) {

        ArrayList<Product> products =
                productDAO.getAllProducts();

        for (Product product : products) {

            if (product.getProductId() == productId) {
                return product;
            }
        }

        return null;
    }

    // Display all products
    public ArrayList<Product> getAllProducts() {

        return productDAO.getAllProducts();
    }

    // Update product price
    public void updateProductPrice(int productId, double newPrice) {

        if (newPrice <= 0) {
            System.out.println("Invalid price!");
            return;
        }

        boolean result =
                productDAO.updateProductPrice(productId, newPrice);

        if (result) {
            System.out.println("Product price updated successfully!");
        } else {
            System.out.println("Product not found or update failed!");
        }
    }

    // Update stock
    public void updateStock(int productId, int quantity) {

        boolean result = productDAO.updateStock(productId, quantity);

        if (result) {
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Stock update failed!");
        }
    }
}
