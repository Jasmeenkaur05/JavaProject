package gstbilling.util;

import gstbilling.dao.InvoiceCancellationDAO;

public class InvoiceCancellationTest {

    public static void main(String[] args) {

        InvoiceCancellationDAO dao =
                new InvoiceCancellationDAO();

        dao.cancelInvoice(1001);
    }
}