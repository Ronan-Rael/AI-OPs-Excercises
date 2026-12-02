package com.banking.database;

import java.util.UUID;

import com.banking.exception.InvalidCustomerException;
import com.banking.model.Customer;

import java.util.HashSet;

public class DatabaseConnection {
	private static volatile DatabaseConnection instance;
	
	// TODO delete this later, only for testing purposes
	HashSet<Customer> customers = new HashSet<Customer>();
	
	private DatabaseConnection() {
	}
	
	public static DatabaseConnection getInstance() {
		if(instance == null) {
			// TODO instantiate
			instance = new DatabaseConnection();
		}
		
		return instance;
	}
	
	public void createCustomer(UUID id, String name, String email, String phoneNumber){
		// TODO dummy code, make actually connect to database
		customers.add(new Customer(id, name, email, phoneNumber));
	}
	
	public Customer getCustomer(String id) throws InvalidCustomerException {
		if(customers.contains(new Customer(UUID.fromString(id), "", "", ""))) {
			for(Customer c : customers) {
				if(c.equals(new Customer(UUID.fromString(id), "", "", ""))) {
					return c;
				}
			}
			return null;
		}
		else {
			throw new InvalidCustomerException("No customer of ID " + id);
		}
	}
}
