package com.banking.test;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import com.banking.database.DatabaseConnection;

class DatabaseConnectionTest {

	@Test
	void testGetConnection() {
	    DatabaseConnection instance = new DatabaseConnection(); // Replace with the actual class name
	    Connection connection = instance.getConnection();

	    assertNotNull(connection, "Database connection should not be null");

	    try {
	        assertTrue(connection.isValid(5), "Database connection should be operable");
	    } catch (SQLException e) {
	        fail("Unable to validate database connection: " + e.getMessage());
	    } finally {
	        try {
	            connection.close();
	        } catch (SQLException e) {
	            fail("Unable to close database connection: " + e.getMessage());
	        }
	    }
	}

}
