package gstbilling.util;

import gstbilling.dao.ProductDAO;
import gstbilling.model.Product;

public class ProductTest {

    public static void main(String[] args) {

        Product product = new Product(
                1,
                "Notebook",
                100.00,
                18.00,
                50
        );

        ProductDAO dao = new ProductDAO();

        boolean result = dao.addProduct(product);

        if (result) {
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Product could not be added!");
        }
    }
}

