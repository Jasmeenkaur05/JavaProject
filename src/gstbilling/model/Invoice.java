package gstbilling.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Invoice {

    private int invoiceId;
    private BusinessCustomer customer;
    private LocalDate invoiceDate;
    private ArrayList<InvoiceItem> items;
    private double taxableAmount;
    private double totalTax;
    private double grandTotal;
    private String status;

    // Constructor
    public Invoice(int invoiceId, BusinessCustomer customer) {

        this.invoiceId = invoiceId;
        this.customer = customer;
        this.invoiceDate = LocalDate.now();
        this.items = new ArrayList<>();

        this.taxableAmount = 0;
        this.totalTax = 0;
        this.grandTotal = 0;

        this.status = "ACTIVE";
    }

    // Add product to invoice
    public void addItem(InvoiceItem item) {

        items.add(item);
        calculateTotal();
    }

    // Calculate invoice total
    public void calculateTotal() {

        taxableAmount = 0;
        totalTax = 0;

        for (InvoiceItem item : items) {

            taxableAmount += item.getTaxableValue();
            totalTax += item.getTaxAmount();
        }

        grandTotal = taxableAmount + totalTax;
    }

    // Cancel invoice
    public void cancelInvoice() {
        status = "CANCELLED";
    }

    // Getters
    public int getInvoiceId() {
        return invoiceId;
    }

    public BusinessCustomer getCustomer() {
        return customer;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public ArrayList<InvoiceItem> getItems() {
        return new ArrayList<>(items);
    }

    public double getTaxableAmount() {
        return taxableAmount;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    public String getStatus() {
        return status;
    }

    // Display invoice
    @Override
    public String toString() {

        return "\n========== GST INVOICE =========="
                + "\nInvoice ID: " + invoiceId
                + "\nCustomer: " + customer.getBusinessName()
                + "\nDate: " + invoiceDate
                + "\nStatus: " + status
                + "\nProducts: " + items.size()
                + "\nTaxable Amount: Rs. " + taxableAmount
                + "\nTotal GST: Rs. " + totalTax
                + "\nGrand Total: Rs. " + grandTotal
                + "\n================================";
    }
}

