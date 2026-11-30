package gstbilling.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import gstbilling.model.BusinessCustomer;
import gstbilling.util.DBConnection;

public class CustomerDAO {

    // Save customer into database
    public boolean addCustomer(BusinessCustomer customer) {

        String sql = "INSERT INTO customers "
                + "(business_name, contact_person, gstin, state, state_code) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getBusinessName());
            ps.setString(2, customer.getContactPerson());
            ps.setString(3, customer.getGstin());
            ps.setString(4, customer.getState());
            ps.setString(5, customer.getStateCode());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error adding customer!");
            e.printStackTrace();
            return false;
        }
    }
}

	
	


