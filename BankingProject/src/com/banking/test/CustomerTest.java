package com.banking.test;

import java.util.UUID;

import com.banking.exception.InvalidCustomerException;
import com.banking.model.Customer;
import com.banking.operations.BankingOperations;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class CustomerTest {
	
	static BankingOperations bankOps;
	
	@BeforeAll
	static void setupDatabase() {
		bankOps = new BankingOperations();
	}

	// Test Customer equality
	@Test
	void equality() {
		Customer c1 = new Customer(0, "", "", "");
		Customer c2 = new Customer(0, "a", "b", "c");
		
		assertEquals(c1, c2);
		
		Customer c3 = new Customer(1, "a", "b", "c");
		
		assertNotEquals(c2, c3);
	}
	
	// Test Invalid Customer
	@Test
	void invalid() {
		try {
			bankOps.viewCustomerDetails(0);
			fail("No exception.");
		} catch (InvalidCustomerException e) {
			System.out.println("Proper Exception");
		}
	}
	
	// Test Customer entry
	
}
