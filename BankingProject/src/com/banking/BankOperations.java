package com.banking;
import java.util.UUID;

import com.banking.exception.*;

public interface BankOperations {
	public void createCustomer(UUID id, String name, String email, String phoneNumber);
	public void createAccount() throws InvalidCustomerException;
	public void viewCustomerDetails(UUID id) throws InvalidCustomerException;
	public void depositMoney() throws InvalidAccountException;
	public void withdrawMoney() throws InsufficientBalanceException;
	public void checkAccountBalance() throws InvalidAccountException;
	public void transferMoney() throws InsufficientBalanceException;
	public void viewTransactionHistory() throws InvalidAccountException;
}
