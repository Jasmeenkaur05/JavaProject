package gstbilling.service;

import java.util.HashMap;
import java.util.ArrayList;

import gstbilling.model.Product;

public class ProductService {

    private HashMap<Integer, Product> products =
            new HashMap<>();

    // Add product
    public void addProduct(Product product) {

        if (products.containsKey(product.getProductId())) {
            System.out.println("Product ID already exists!");
            return;
        }

        products.put(product.getProductId(), product);

        System.out.println("Product added successfully!");
    }

    // Search product
    public Product getProduct(int productId) {

        return products.get(productId);
    }

    // Display all products
    public ArrayList<Product> getAllProducts() {

        return new ArrayList<>(products.values());
    }

    // Update product price
    public void updateProductPrice(int productId, double newPrice) {

        Product product = products.get(productId);

        if (product != null && newPrice > 0) {

            product.setPrice(newPrice);
            System.out.println("Product price updated!");

        } else {

            System.out.println("Product not found or invalid price!");
        }
    }

    // Remove product
    public void removeProduct(int productId) {

        if (products.containsKey(productId)) {

            products.remove(productId);
            System.out.println("Product removed successfully!");

        } else {

            System.out.println("Product not found!");
        }
    }
}
