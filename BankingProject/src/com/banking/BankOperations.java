package com.banking;
import java.util.UUID;

//import com.banking.exception.*;
import com.banking.model.Account;
import com.banking.model.CustomerDTO;

public interface BankOperations {
	public void createCustomer(CustomerDTO customer);
	public void createAccount(Account account);
	public void viewCustomerDetails();
	public void depositMoney(long accountToDeposit, double toDeposit);
	public void withdrawMoney(long accountToWithdraw, double toWithdraw);
	public void checkAccountBalance(long accountToCheck);
	public void transferMoney(long accountNumber1, long accountNumber2, double toTransfer);
	public void viewTransactionHistory(long accountToView);
}
