package com.banking.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Account {
	
	protected long accountNumber;
	protected int customerID;
	protected AccountType accountType;
	protected double accountBalance;
	protected LocalDate dateCreated;
	protected double interestRate;
	
	public double getInterestRate() {
		return this.interestRate;
	}
	
	public long getAccountNumber(){
		return accountNumber;
	}
	
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public int getCustomerId() {
		return customerID;
	}

	public void setCustomerId(int customerId) {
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
	
	Account(){
		
	}
	
	Account(long accountNumber, int customerID, AccountType accountType, double accountBalance, LocalDate dateCreated){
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
