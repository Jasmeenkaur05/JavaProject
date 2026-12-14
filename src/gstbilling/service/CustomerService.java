
package gstbilling.service;

import java.util.ArrayList;

import gstbilling.dao.CustomerDAO;
import gstbilling.model.BusinessCustomer;

public class CustomerService {

    private CustomerDAO customerDAO = new CustomerDAO();

    // Register customer in database
    public void registerCustomer(BusinessCustomer customer) {

        boolean result = customerDAO.addCustomer(customer);

        if (result) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Customer registration failed!");
        }
    }

    // Search customer by ID
    public BusinessCustomer getCustomer(int customerId) {

        ArrayList<BusinessCustomer> customers =
                customerDAO.getAllCustomers();

        for (BusinessCustomer customer : customers) {

            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }

        return null;
    }

    // Display all customers
    public ArrayList<BusinessCustomer> getAllCustomers() {

        return customerDAO.getAllCustomers();
    }

}
