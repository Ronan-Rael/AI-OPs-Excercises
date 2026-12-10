package com.banking.model;

import java.util.Objects;
import java.util.UUID;

public class CustomerDTO {
	
	private int id;
	private String name;
	private String email;
	private String phoneNumber;
	
	public int getID() {
		return id;
	}
	
	public void setID(int id) {
		this.id = id;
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
		return "CustomerDTO [id=" + id + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber + "]";
	}
	
	public String toStringTable() {
	    return String.format(
	        "| %12d | %-25s | %-30s | %-15s |",
	        id,
	        name,
	        email,
	        phoneNumber
	    );
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	public CustomerDTO(int id, String name, String email, String phoneNumber){
		this.id = id;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
	}
}
