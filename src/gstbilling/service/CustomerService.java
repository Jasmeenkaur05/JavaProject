package gstbilling.service;

import java.util.HashMap;
import java.util.ArrayList;

import gstbilling.model.BusinessCustomer;

public class CustomerService {

    private HashMap<Integer, BusinessCustomer> customers =
            new HashMap<>();

    // Register customer
    public void registerCustomer(BusinessCustomer customer) {

        if (customers.containsKey(customer.getCustomerId())) {
            System.out.println("Customer ID already exists!");
            return;
        }

        customers.put(customer.getCustomerId(), customer);

        System.out.println("Customer registered successfully!");
    }

    // Search customer
    public BusinessCustomer getCustomer(int customerId) {

        return customers.get(customerId);
    }

    // Display all customers
    public ArrayList<BusinessCustomer> getAllCustomers() {

        return new ArrayList<>(customers.values());
    }

    // Remove customer
    public void removeCustomer(int customerId) {

        if (customers.containsKey(customerId)) {

            customers.remove(customerId);
            System.out.println("Customer removed successfully!");

        } else {

            System.out.println("Customer not found!");
        }
    }
}

