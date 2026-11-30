package gstbilling.util;

import gstbilling.dao.InvoiceDAO;
import gstbilling.dao.InvoiceItemDAO;

import gstbilling.model.BusinessCustomer;
import gstbilling.model.Product;
import gstbilling.model.Invoice;
import gstbilling.model.InvoiceItem;

public class InvoiceTest {

    public static void main(String[] args) {

        // Sample customer
        BusinessCustomer customer = new BusinessCustomer(
                1,
                "ABC Traders",
                "Rahul Sharma",
                "03ABCDE1234F1Z5",
                "Punjab",
                "03"
        );

        // Sample product
        Product product = new Product(
                1,
                "Notebook",
                100.00,
                18.00,
                50
        );

        // Create invoice
        Invoice invoice = new Invoice(1001, customer);

        // Add product with quantity 2
        InvoiceItem item = new InvoiceItem(
                product, 2, "03", "03"
        );

        invoice.addItem(item);

        // Save invoice
        InvoiceDAO invoiceDAO = new InvoiceDAO();

        boolean invoiceSaved = invoiceDAO.addInvoice(invoice);

        if (invoiceSaved) {

            System.out.println("Invoice saved successfully!");

            // Save invoice items
            InvoiceItemDAO itemDAO = new InvoiceItemDAO();

            boolean itemsSaved = itemDAO.addInvoiceItems(invoice);

            if (itemsSaved) {
                System.out.println("Invoice items saved successfully!");
                System.out.println(invoice);
            }

        } else {
            System.out.println("Invoice could not be saved!");
        }
    }
}

