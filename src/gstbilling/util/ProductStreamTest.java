
package gstbilling.util;

import java.util.ArrayList;
import java.util.List;

import gstbilling.model.Product;
import gstbilling.service.ProductStreamService;

public class ProductStreamTest {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product(1, "Notebook", 100, 18, 50));
        products.add(new Product(2, "Pen", 20, 12, 100));
        products.add(new Product(3, "Bag", 500, 18, 20));

        ProductStreamService service =
                new ProductStreamService();

        System.out.println("===== ALL PRODUCTS =====");
        service.displayProducts(products);

        System.out.println("\n===== PRODUCTS ABOVE ₹50 =====");

        List<Product> filteredProducts =
                service.filterProductsByPrice(products, 50);

        service.displayProducts(filteredProducts);
    }
}

