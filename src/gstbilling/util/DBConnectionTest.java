package gstbilling.util;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {

	public static void main(String[] args) {

	        Connection con = DBConnection.getConnection();

	        if (con != null) {

	            System.out.println("Java connected to MySQL successfully!");

	            try {
	                con.close();
	                System.out.println("Connection closed successfully!");

	            } catch (SQLException e) {
	                e.printStackTrace();
	            }

	        } else {
	            System.out.println("Database connection failed!");
	        }
	    }
	}

