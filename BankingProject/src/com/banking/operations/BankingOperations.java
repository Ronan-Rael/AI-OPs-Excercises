package com.banking.operations;
import java.util.List;
import java.util.UUID;

import com.banking.BankOperations;
import com.banking.database.DatabaseConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidCustomerException;

import com.banking.model.*;

public class BankingOperations implements BankOperations{
	
	DatabaseConnection dbc;
	
	public BankingOperations(){
		dbc = new DatabaseConnection();
	}
	
	@Override
	public void createCustomer(CustomerDTO customer) {
		dbc.createCustomer(customer);
	}

	@Override
	public void createAccount(Account account) {
		dbc.createAccount(account);
	}

	@Override
	public void viewCustomerDetails() {
		String header = String.format(
			    "| %12s | %-25s | %-30s | %-15s | %-12s |",
			    "ID",
			    "Name",
			    "Email",
			    "PhoneNumber",
			    "Transactions"
			);
		String footer =
			    "|--------------|---------------------------|--------------------------------|-----------------|---------------|";

		

		List<CustomerDTO> customers = dbc.getAllCustomers();
		System.out.println(header);
		for(CustomerDTO c : customers) {
			System.out.println(c.toStringTable());
			List<Account> accountsOfC = dbc.getCustomerAccounts(c.getID());
			for(Account a : accountsOfC) {
				System.out.println("|" + " ".repeat(93) + "| " + a.getAccountNumber());
			}
			System.out.println(footer);
		}
	}

	@Override
	public void depositMoney(long accountToDeposit, double toDeposit) {
		dbc.depositTransaction(accountToDeposit, toDeposit);
		
	}

	@Override
	public void withdrawMoney(long accountToWithdraw, double toWithdraw) {
		dbc.withdrawlTransaction(accountToWithdraw, toWithdraw);
		
	}

	@Override
	public void checkAccountBalance(long accountToCheck) {
		double accountBalance = dbc.getAccountBalance(accountToCheck);
		System.out.println("Account Balance: " + accountBalance);
	}

	@Override
	public void transferMoney(long accountNumber1, long accountNumber2, double toTransfer) {
		dbc.transferTransaction(accountNumber1, accountNumber2, toTransfer);
		
	}

	@Override
	public void viewTransactionHistory(long accountToView) {
		List<Transaction> transactions = dbc.getAccountTransactions(accountToView);
		if(transactions.size() == 0) {
			System.out.println("Account " + accountToView + " has no transactions...");
		}
		System.out.println("Transactions for account " + accountToView + ": ");
		String header =
			    "| TransactionID  | AccountNumber   | TransactionType | Amount       | TransactionRef            | Date/Time           |\n"
			  + "|----------------|-----------------|-----------------|--------------|---------------------------|---------------------|";
		String footer =
			    "|------------------|--------------|-----------------|------------------|--------------|---------------|------------|";
		System.out.println(header);
		transactions.stream()
		.forEach(t -> System.out.println(t.toStringTable()));

		
		System.out.println(footer);
		
		
	}
	
}
