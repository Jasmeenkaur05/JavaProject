
package gstbilling.service;

import java.util.List;
import java.util.stream.Collectors;
import gstbilling.model.Product;

public class ProductStreamService {

    public List<Product> filterProductsByPrice(
            List<Product> products, double minPrice) {

        return products.stream()
                .filter(p -> p.getPrice() >= minPrice)
                .collect(Collectors.toList());
    }

    public void displayProducts(List<Product> products) {

        products.stream()
                .forEach(System.out::println);
    }
}

