package com.banking.model;
import java.util.Objects;
import java.util.UUID;

public class Customer {
	
	private UUID id;
	private String name;
	private String email;
	private String phoneNumber;
	
	public UUID getID() {
		return id;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}	
	
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber + "]";
	}
	
	@Override
	public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer user = (Customer) o;
        return id == user.id; // Compare only by ID
    }
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	public Customer(UUID id, String name, String email, String phoneNumber){
		this.id = id;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
	}

	public static void main(String[] args) {
		
	}

}
