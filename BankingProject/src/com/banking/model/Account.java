package com.banking.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public abstract class Account {
	
	protected long accountNumber;
	protected UUID customerID;
	protected AccountType accountType;
	protected double accountBalance;
	protected LocalDate dateCreated;
	
	public long getAccountNumber(){
		return accountNumber;
	}
	
	public UUID getCustomerId() {
		return customerID;
	}

	public void setCustomerId(UUID customerId) {
		this.customerID = customerId;
	}

	public AccountType getAccountType() {
		return accountType;
	}
	
	@Override
	public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account user = (Account) o;
        return accountNumber == user.accountNumber; // Compare only by account number
    }
	
	@Override
	public int hashCode() {
		return Objects.hash(accountNumber);
	}

	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}



	public double getAccountBalance() {
		return accountBalance;
	}



	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}



	public LocalDate getDateCreated() {
		return dateCreated;
	}



	public void setDateCreated(LocalDate dateCreated) {
		this.dateCreated = dateCreated;
	}
	
	Account(long accountNumber, UUID customerID, AccountType accountType, double accountBalance, LocalDate dateCreated){
		this.accountNumber = accountNumber;
		this.customerID = customerID;
		this.accountType = accountType;
		this.accountBalance = accountBalance;
		this.dateCreated = dateCreated;
	}
	
	

	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", customerID=" + customerID + ", accountType=" + accountType
				+ ", accountBalance=" + accountBalance + ", dateCreated=" + dateCreated + "]";
	}

	public static void main(String[] args) {

	}

}
