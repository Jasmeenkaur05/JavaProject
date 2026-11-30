
package gstbilling.model;

import java.util.HashMap;
import gstbilling.service.GSTCalculator;

public class InvoiceItem {

    private Product product;
    private int quantity;

    private double taxableValue;
    private double cgst;
    private double sgst;
    private double igst;
    private double taxAmount;
    private double totalAmount;

    // Constructor
    public InvoiceItem(Product product, int quantity,
                       String sellerStateCode,
                       String buyerStateCode) {

        this.product = product;
        this.quantity = quantity;

        this.taxableValue = product.getPrice() * quantity;

        HashMap<String, Double> taxDetails =
                GSTCalculator.calculateGST(
                        taxableValue,
                        product.getGstRate(),
                        sellerStateCode,
                        buyerStateCode
                );

        this.cgst = taxDetails.get("CGST");
        this.sgst = taxDetails.get("SGST");
        this.igst = taxDetails.get("IGST");

        this.taxAmount = cgst + sgst + igst;
        this.totalAmount = taxableValue + taxAmount;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTaxableValue() {
        return taxableValue;
    }

    public double getCgst() {
        return cgst;
    }

    public double getSgst() {
        return sgst;
    }

    public double getIgst() {
        return igst;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {

        return "\nProduct: " + product.getProductName()
                + "\nQuantity: " + quantity
                + "\nTaxable Value: Rs. " + taxableValue
                + "\nCGST: Rs. " + cgst
                + "\nSGST: Rs. " + sgst
                + "\nIGST: Rs. " + igst
                + "\nTotal GST: Rs. " + taxAmount
                + "\nTotal Amount: Rs. " + totalAmount;
    }
}
