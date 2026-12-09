package com.banking.model;
import java.util.Objects;
import java.util.UUID;

public class Customer {
	
	private int id;
	private String name;
	private String email;
	private String phoneNumber;
	
	public void setID(int id) {
		this.id = id;
	}
	
	public int getID() {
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
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return this.id == other.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(email, Integer.valueOf(id), name, phoneNumber);
	}
	
	public Customer() {
		
	}

	public Customer(int id, String name, String email, String phoneNumber){
		this.id = id;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
	}

	public static void main(String[] args) {
		
	}

}
