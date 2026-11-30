
package gstbilling.service;

import java.util.ArrayList;
import java.util.HashMap;

import gstbilling.model.Invoice;
import gstbilling.model.InvoiceItem;
import gstbilling.model.BusinessCustomer;
import gstbilling.model.Product;

public class InvoiceService {

    private HashMap<Integer, Invoice> invoices =
            new HashMap<>();

    private String sellerStateCode;

    // Constructor
    public InvoiceService(String sellerStateCode) {
        this.sellerStateCode = sellerStateCode;
    }

    // Create invoice
    public void createInvoice(int invoiceId,
                              BusinessCustomer customer) {

        if (invoices.containsKey(invoiceId)) {
            System.out.println("Invoice ID already exists!");
            return;
        }

        if (customer == null) {
            System.out.println("Invalid customer!");
            return;
        }

        Invoice invoice = new Invoice(invoiceId, customer);

        invoices.put(invoiceId, invoice);

        System.out.println("Invoice created successfully!");
    }

    // Add product to invoice
    public void addProductToInvoice(int invoiceId,
                                    Product product,
                                    int quantity) {

        Invoice invoice = invoices.get(invoiceId);

        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }

        if (!invoice.getStatus().equals("ACTIVE")) {
            System.out.println("Cannot modify cancelled invoice!");
            return;
        }

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        if (quantity > product.getQuantityAvailable()) {
            System.out.println("Insufficient stock!");
            return;
        }

        InvoiceItem item = new InvoiceItem(
                product,
                quantity,
                sellerStateCode,
                invoice.getCustomer().getStateCode()
        );

        invoice.addItem(item);

        product.setQuantityAvailable(
                product.getQuantityAvailable() - quantity
        );

        System.out.println("Product added to invoice successfully!");
    }

    // Search invoice
    public Invoice getInvoice(int invoiceId) {

        return invoices.get(invoiceId);
    }

    // Display all invoices
    public ArrayList<Invoice> getAllInvoices() {

        return new ArrayList<>(invoices.values());
    }

    // Cancel invoice
    public void cancelInvoice(int invoiceId) {

        Invoice invoice = invoices.get(invoiceId);

        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }

        if (invoice.getStatus().equals("CANCELLED")) {
            System.out.println("Invoice is already cancelled!");
            return;
        }

        // Restore product stock
        for (InvoiceItem item : invoice.getItems()) {

            Product product = item.getProduct();

            product.setQuantityAvailable(
                    product.getQuantityAvailable()
                            + item.getQuantity()
            );
        }

        invoice.cancelInvoice();

        System.out.println("Invoice cancelled successfully!");
    }

    // Create correction invoice
    public void createCorrectionInvoice(int newInvoiceId,
                                        BusinessCustomer customer) {

        if (customer == null) {
            System.out.println("Invalid customer!");
            return;
        }

        createInvoice(newInvoiceId, customer);
    }

    // Display invoice details
    public void displayInvoice(int invoiceId) {

        Invoice invoice = invoices.get(invoiceId);

        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }

        System.out.println(invoice);

        for (InvoiceItem item : invoice.getItems()) {
            System.out.println(item);
        }
    }
}