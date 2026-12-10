package com.banking.model;

import java.time.LocalDate;

import java.util.UUID;

public class SavingsAccount extends Account{
	
	public static final double minimumBalance = 100.0;

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
	
	public SavingsAccount() {
		super();
		this.accountType = AccountType.SAVINGS;
	}
	
	public SavingsAccount(long accountNumber, int customerId, double accountBalance, LocalDate dateCreated, double interestRate){
		super(accountNumber, customerId, AccountType.SAVINGS, accountBalance, dateCreated);
		this.interestRate = interestRate;
	}
	
	@Override
	public String toString() {
		return "Savings Account [accountNumber=" + accountNumber + ", customerID=" + customerID + ", accountType=" + accountType
				+ ", accountBalance=" + accountBalance + ", dateCreated=" + dateCreated + ", interestRate = " + interestRate + "]";
	}
	
	public String toStringTable() {
	    return String.format(
	        "| %-16d | %-12d | %-15s | %16.2f | %-12s | %13.2f |",
	        accountNumber,
	        customerID,
	        accountType,
	        accountBalance,
	        dateCreated,
	        interestRate
	    );
	}


	public static void main(String[] args) {
		Account sa = new SavingsAccount(101, 0 , 200, LocalDate.now(), 2);
		System.out.println(sa);
	}

}
