
package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import gstbilling.model.BusinessCustomer;
import gstbilling.util.DBConnection;

public class CustomerDAO {

    // Add customer to database
    public boolean addCustomer(BusinessCustomer customer) {

        String sql = "INSERT INTO customers "
                + "(business_name, contact_person, gstin, state, state_code) "
                + "VALUES (?, ?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return false;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getBusinessName());
            ps.setString(2, customer.getContactPerson());
            ps.setString(3, customer.getGstin());
            ps.setString(4, customer.getState());
            ps.setString(5, customer.getStateCode());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer added successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error adding customer!");
            e.printStackTrace();
        }

        return false;
    }

    // Display all customers
    public ArrayList<BusinessCustomer> getAllCustomers() {

        ArrayList<BusinessCustomer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database connection unavailable!");
            return customers;
        }

        try (con;
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                BusinessCustomer customer = new BusinessCustomer(
                        rs.getInt("customer_id"),
                        rs.getString("business_name"),
                        rs.getString("contact_person"),
                        rs.getString("gstin"),
                        rs.getString("state"),
                        rs.getString("state_code")
                );

                customers.add(customer);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching customers!");
            e.printStackTrace();
        }

        return customers;
    }
}
