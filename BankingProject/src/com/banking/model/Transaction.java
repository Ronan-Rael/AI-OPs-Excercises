package com.banking.model;
import java.time.LocalDateTime;

public class Transaction {
	
	private int transactionID;
	private long accountNumber;
	private TransactionType transactionType;
	private double amount;
	// Records the two participants in the transaction.
	// Format rules:
	// Withdrawl: <AccountID>WX
	// Deposit: <AccountID>DX
	// Transfer: <Account1ID>T<Account2ID>
	private String transactionRef;
	private LocalDateTime transactionDateTime;
	
	
	
	@Override
	public String toString() {
		return "Transaction [transactionID=" + transactionID + ", accountNumber=" + accountNumber + ", transactionType="
				+ transactionType + ", amount=" + amount + ", transactionRef=" + transactionRef
				+ ", transactionDateTime=" + transactionDateTime + "]";
	}

	public void setTransactionId(int transactionID) {
		this.transactionID = transactionID;
	}
	
	public int getTransactionId() {
		return transactionID;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}



	public TransactionType getTransactionType() {
		return transactionType;
	}



	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}



	public double getAmount() {
		return amount;
	}



	public void setAmount(double amount) {
		this.amount = amount;
	}



	public String getTransactionRef() {
		return transactionRef;
	}



	public void setTransactionRef(String transactionRef) {
		this.transactionRef = transactionRef;
	}



	public LocalDateTime getTransactionDate() {
		return transactionDateTime;
	}



	public void setTransactionDate(LocalDateTime transactionDateTime) {
		this.transactionDateTime = transactionDateTime;
	}
	
	public Transaction() {
		
	}
	
	public Transaction(int transactionID, long accountNumber, TransactionType transactionType, double amount, String transactionRef, LocalDateTime transactionDateTime){
		this.transactionID = transactionID;
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionRef = transactionRef;
		this.transactionDateTime = transactionDateTime;
	}

	public static void main(String[] args) {

	}

}
