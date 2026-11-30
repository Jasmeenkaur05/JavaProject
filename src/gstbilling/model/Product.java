package gstbilling.model;

public class Product {

    private int productId;
    private String productName;
    private double price;
    private double gstRate;
    private int quantityAvailable;

    // Constructor
    public Product(int productId, String productName,
                   double price, double gstRate,
                   int quantityAvailable) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.gstRate = gstRate;
        this.quantityAvailable = quantityAvailable;
    }

    // Getters
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public double getGstRate() {
        return gstRate;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    // Setters
    public void setPrice(double price) {
        this.price = price;
    }

    public void setGstRate(double gstRate) {
        this.gstRate = gstRate;
    }

    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    // Display product details
    @Override
    public String toString() {
        return "Product ID: " + productId
                + "\nProduct Name: " + productName
                + "\nPrice: Rs. " + price
                + "\nGST Rate: " + gstRate + "%"
                + "\nAvailable Quantity: " + quantityAvailable;
    }
}

