package gstbilling.util;

import gstbilling.dao.InvoiceItemViewDAO;

public class InvoiceItemViewTest {

    public static void main(String[] args) {

        InvoiceItemViewDAO dao = new InvoiceItemViewDAO();

        dao.displayInvoiceItems(1001);
    }
}

