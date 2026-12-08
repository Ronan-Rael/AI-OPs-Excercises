package com.banking;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

import com.banking.model.*;
import com.banking.database.*;
import com.banking.utility.*;

public class Main {

	public static void main(String[] args) {
		DatabaseConnection dbc = new DatabaseConnection();
		
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("====================================\r\n"
					+ "       BANKING MANAGEMENT SYSTEM\r\n"
					+ "====================================\r\n"
					+ "\r\n"
					+ "1. Create Customer\r\n"
					+ "2. Create Bank Account\r\n"
					+ "3. View Customer Details\r\n"
					+ "4. Deposit Money\r\n"
					+ "5. Withdraw Money\r\n"
					+ "6. Check Account Balance\r\n"
					+ "7. Transfer Money\r\n"
					+ "8. View Transaction History\r\n"
					+ "9. Exit\r\n"
					+ "\r\n"
					+ "Enter your choice:");
			int choice = sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:				
				System.out.println("Creating customer.");
				System.out.println("Enter customer name: ");
				String name = sc.nextLine();
				
				String email = InputUtility.getValidEmail(sc);

				String number = InputUtility.getValidPhoneNumber(sc);
				
				CustomerDTO newCust = new CustomerDTO(0, name, email, number);
				dbc.createCustomer(newCust);
				
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 2:
				System.out.println("Creating bank account.");
				int customerId;
				
				// Get a valid customerId, checking if its in the database.
				// Keeping this in main so the exit interaction can occur in the case of a database error
				while(true) {
					while(true) {
						try {
							System.out.println("Enter customer ID:");
							customerId = sc.nextInt();
							sc.nextLine();
							break;
						} catch(InputMismatchException e) {
							System.out.println("Please input a valid integer for customer ID.");
							sc.nextLine();
						}
					}
					
					if((customerId < 0) || dbc.checkCustomerExists(customerId)) {
						break;
					}
					System.out.println("Customer could not be fetched. Try again, or enter -1 as an ID to exit.");
				}
				if(customerId < 0) {
					break;
				}
				
				// Get a valid account type
				AccountType accountType = InputUtility.getValidAccountType(sc);
				
				double starterBalance;
				double interest= 0.0;
				Account newAccount;
				switch(accountType) {
				case SAVINGS:
					System.out.println("Enter starting balance: ");
					starterBalance = InputUtility.getValidSavingsBalance(sc);
					
					System.out.println("Enter interest rate: ");
					interest = InputUtility.getValidPositiveNumber(sc);
										
					newAccount = new SavingsAccount(0, customerId, starterBalance, LocalDate.now(), interest);
					dbc.createAccount(newAccount);
					break;
				case CURRENT:
					System.out.println("Enter starting balance: ");
					starterBalance = InputUtility.getValidPositiveNumber(sc);
					
					newAccount = new CurrentAccount(0, customerId, starterBalance, LocalDate.now());
					dbc.createAccount(newAccount);
					break;
				default:
					System.out.println("Something bizarre occurred!");
					System.exit(1);
					break;
				}
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 3:
				System.out.println("Viewing customer details.");
				List<CustomerDTO> customers = dbc.getAllCustomers();
				for(CustomerDTO c : customers) {
					System.out.println(c);
					List<Account> accountsOfC = dbc.getCustomerAccounts(c.getID());
					for(Account a : accountsOfC) {
						System.out.println("\t" + a);
					}
				}
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 4:
				System.out.println("Depositing money.");
				
				long accountToDeposit = InputUtility.getValidAccountNumber(sc, dbc);
				
				
				if(accountToDeposit < 0) {
					break;
				}
				
				double toDeposit = InputUtility.getValidDeposit(sc, dbc, accountToDeposit);
				
				if(toDeposit < 0) {
					break;
				}
				
				dbc.depositTransaction(accountToDeposit, toDeposit);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 5:
				System.out.println("Withdrawing money.");
				long accountToWithdraw = InputUtility.getValidAccountNumber(sc, dbc);
				
				if(accountToWithdraw < 0) {
					break;
				}
				
				double toWithdraw = InputUtility.getValidWithdrawl(sc, dbc, accountToWithdraw);
				
				if(toWithdraw < 0) {
					break;
				}
				dbc.withdrawlTransaction(accountToWithdraw, toWithdraw);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 6:
				System.out.println("Checking account balance.");
				long accountNumber = InputUtility.getValidAccountNumber(sc, dbc);
				if(accountNumber < 0) {
					break;
				}
				double accountBalance = dbc.getAccountBalance(accountNumber);
				System.out.println("Account Balance: " + accountBalance);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 7:
				System.out.println("Transferring money.");
				System.out.println("Enter the account the transfer will be From.");
				long accountNumber1 = InputUtility.getValidAccountNumber(sc, dbc);
				if(accountNumber1 < 0) {
					break;
				}
				System.out.println("Enter the account the transfer will be To.");
				long accountNumber2 = InputUtility.getValidAccountNumber(sc, dbc);
				if(accountNumber2 < 0) {
					break;
				}
				
				double toTransfer = InputUtility.getValidTransfer(sc, dbc, accountNumber1, accountNumber2);
				if(toTransfer < 0) {
					break;
				}
				
				dbc.transferTransaction(accountNumber1, accountNumber2, toTransfer);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 8:
				System.out.println("Viewing transaction history.");
				
				long accountToView = InputUtility.getValidAccountNumber(sc, dbc);
				List<Transaction> transactions = dbc.getAccountTransactions(accountToView);
				if(transactions.size() == 0) {
					System.out.println("Account " + accountToView + " has no transactions...");
				}
				
				transactions.stream()
							.forEach(System.out::println);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 9:
				System.out.println("Exiting");
				sc.close();
				System.exit(0);
				return;
			default:
				System.out.println("Invalid option.");
				break;
			}
		}
		
		
	}

}
