package gstbilling.util;

import gstbilling.dao.CustomerDAO;
import gstbilling.model.BusinessCustomer;

public class CustomerTest {

    public static void main(String[] args) {

        BusinessCustomer customer = new BusinessCustomer(
                1,
                "ABC Traders",
                "Rahul Sharma",
                "03ABCDE1234F1Z5",
                "Punjab",
                "03"
        );

        CustomerDAO dao = new CustomerDAO();

        boolean result = dao.addCustomer(customer);

        if (result) {
            System.out.println("Customer added successfully!");
        } else {
            System.out.println("Customer could not be added!");
        }
    }
}

