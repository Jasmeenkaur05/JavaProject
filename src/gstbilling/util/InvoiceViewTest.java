package gstbilling.util;

import gstbilling.dao.InvoiceViewDAO;

public class InvoiceViewTest {

    public static void main(String[] args) {

        InvoiceViewDAO dao = new InvoiceViewDAO();

        dao.displayAllInvoices();
    }
}

