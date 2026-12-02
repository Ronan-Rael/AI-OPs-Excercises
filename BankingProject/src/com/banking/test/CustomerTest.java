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
		UUID id = UUID.randomUUID();
		Customer c1 = new Customer(id, "", "", "");
		Customer c2 = new Customer(id, "a", "b", "c");
		
		assertEquals(c1, c2);
		
		Customer c3 = new Customer(UUID.randomUUID(), "a", "b", "c");
		
		assertNotEquals(c2, c3);
	}
	
	// Test Invalid Customer
	@Test
	void invalid() {
		try {
			bankOps.viewCustomerDetails(UUID.randomUUID());
			fail("No exception.");
		} catch (InvalidCustomerException e) {
			System.out.println("Proper Exception");
		}
	}
	
	// Test Customer entry
	
}
