package com.banking.model;

import java.time.LocalDate;

import java.util.UUID;

public class CurrentAccount extends Account{
	
	public CurrentAccount(){
		super();
		this.accountType = AccountType.CURRENT;
	}
	
	public CurrentAccount(long accountNumber, int customerId, double accountBalance, LocalDate dateCreated){
		super(accountNumber, customerId, AccountType.CURRENT, accountBalance, dateCreated);
		this.interestRate = 0.0;
	}
	
	@Override
	public String toString() {
		return "Current Account [accountNumber=" + accountNumber + ", customerID=" + customerID + ", accountType=" + accountType
				+ ", accountBalance=" + accountBalance + ", dateCreated=" + dateCreated + "]";
	}
	
	public static void main(String[] args) {
		
	}
}
