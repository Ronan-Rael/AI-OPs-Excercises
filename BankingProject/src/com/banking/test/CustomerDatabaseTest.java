package com.banking.test;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.banking.database.DatabaseConnection;
import com.banking.exception.InvalidCustomerException;
import com.banking.model.*;

class CustomerDatabaseTest {

	static DatabaseConnection dbc;
	
	@BeforeAll
	static void setupDatabase() {
		dbc = new DatabaseConnection();
	}
	
	@Test
	void testInvalid() {
		try {
			dbc.getCustomer(-1);
			fail();
		}
		catch(InvalidCustomerException e) {
			System.out.println("Invalid customer out sucessfully!");
		}
	}
	
	@Test
	void testCreateAndRead() {
		dbc.createCustomer(new CustomerDTO(0, "Testuser", "e@mail.com", "111-111-1111"));		
		List<CustomerDTO> customers = dbc.getAllCustomers();
		
		for(CustomerDTO c : customers) {
			if(c.getName() == "Testuser") {
				return;
			}
		}
	}
	
	@AfterAll
	static void cleanUpDatabase() {
		String sql = "DELETE FROM customer WHERE FullName='Testuser'";
		try(
				Connection conn = dbc.getConnection();
				Statement statement = conn.createStatement( )){
						
			try {
				statement.executeUpdate(sql);
			} catch(Exception e) {
				e.printStackTrace();
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
