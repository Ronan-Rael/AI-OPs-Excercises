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
					interest = InputUtility.getValidNumber(sc);
										
					newAccount = new SavingsAccount(0, customerId, starterBalance, LocalDate.now(), interest);
					dbc.createAccount(newAccount);
					break;
				case CURRENT:
					System.out.println("Enter starting balance: ");
					starterBalance = InputUtility.getValidNumber(sc);
					
					newAccount = new CurrentAccount(0, customerId, starterBalance, LocalDate.now());
					dbc.createAccount(newAccount);
					break;
				default:
					System.out.println("Something bizarre occurred!");
					System.exit(1);
					break;
				}
				
				break;
			case 3:
				System.out.println("Viewing customer details.");
				List<CustomerDTO> customers = dbc.getAllCustomers();
				for(CustomerDTO c : customers) {
					System.out.println(c);
				}
				break;
			case 4:
				System.out.println("Depositing money.");
				
				long accountToDeposit;
				double toDeposit;
				
				while(true) {
					while(true) {
						try {
							System.out.println("Enter account ID:");
							accountToDeposit = sc.nextInt();
							sc.nextLine();
							break;
						} catch(InputMismatchException e) {
							System.out.println("Please input a valid integer for customer ID.");
							sc.nextLine();
						}
					}
					
					if((accountToDeposit < 0) || dbc.checkAccountExists(accountToDeposit)) {
						break;
					}
					System.out.println("Account could not be fetched. Try again, or enter -1 as an ID to exit.");
				}
				if(accountToDeposit < 0) {
					break;
				}
				
				while(true) {				
					System.out.println("Enter a non-negative amount to deposit, or a negative amount to quit.");
				
					toDeposit = InputUtility.getValidNumber(sc);
					if(toDeposit < 0) {
						break;
					}
					if(toDeposit + dbc.getAccountBalance(accountToDeposit) < 9999999999.99) {
						break;
					}
					else {
						System.out.println("Deposit would cause account to exceed maximum allowed balance.");
					}
				}

				if(toDeposit < 0) {
					break;
				}
				
				
				dbc.deposit(accountToDeposit, toDeposit);
				break;
			case 5:
				System.out.println("Withdrawing money.");
				
				break;
			case 6:
				System.out.println("Checking account balance.");
				long accountId;
				while(true) {
					while(true) {
						try {
							System.out.println("Enter account ID:");
							accountId = sc.nextLong();
							sc.nextLine();
							break;
						} catch(InputMismatchException e) {
							System.out.println("Please input a valid integer for account ID.");
							sc.nextLine();
						}
					}
					
					if((accountId < 0) || dbc.checkAccountExists(accountId)) {
						break;
					}
					System.out.println("Account could not be fetched. Try again, or enter -1 as an ID to exit.");
				}
				if(accountId < 0) {
					break;
				}
				double accountBalance = dbc.getAccountBalance(accountId);
				System.out.println("Account Balance: " + accountBalance);
				break;
			case 7:
				System.out.println("Transferring money.");
				break;
			case 8:
				System.out.println("Viewing transaction history.");
				break;
			case 9:
				System.out.println("Exiting");
				sc.close();
				return;
			default:
				System.out.println("Invalid option.");
				break;
			}
		}
		
		
	}

}
