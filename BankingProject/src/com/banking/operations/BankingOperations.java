package com.banking.operations;
import java.util.UUID;

import com.banking.BankOperations;
import com.banking.database.DatabaseConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidCustomerException;

import com.banking.model.*;

public class BankingOperations implements BankOperations{
	
	DatabaseConnection db;
	
	public BankingOperations(){
	}
	
	@Override
	public void createCustomer(int id, String name, String email, String phoneNumber) {
		// TODO Auto-generated method stub
		db.createCustomer(new CustomerDTO(id, name, email, phoneNumber));
	}

	@Override
	public void createAccount() throws InvalidCustomerException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewCustomerDetails(int id) throws InvalidCustomerException {
		// TODO Auto-generated method stub
	}

	@Override
	public void depositMoney() throws InvalidAccountException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdrawMoney() throws InsufficientBalanceException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void checkAccountBalance() throws InvalidAccountException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void transferMoney() throws InsufficientBalanceException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void viewTransactionHistory() throws InvalidAccountException {
		// TODO Auto-generated method stub
		
	}
	
}
