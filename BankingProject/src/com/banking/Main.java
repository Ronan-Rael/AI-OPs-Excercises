package com.banking;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.logging.*;
import java.io.IOException;
import java.time.LocalDate;

import com.banking.model.*;
import com.banking.operations.BankingOperations;
import com.banking.database.*;
import com.banking.utility.*;

public class Main{

	public static void main(String[] args){
		LogManager.getLogManager().reset();
		Logger rootLogger = Logger.getLogger("");
		rootLogger.setLevel(Level.INFO);
		
		try {
			
			FileHandler fileHandler = new FileHandler("bank.log", true);
			fileHandler.setFormatter(new SimpleFormatter());
			rootLogger.addHandler(fileHandler);
			rootLogger.info("Main program started.");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Logging file could not be created, printing logs to console.");
		}
		
		DatabaseConnection dbc = new DatabaseConnection();
		BankingOperations bops = new BankingOperations();
		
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
			String choiceString = sc.nextLine();
			int choice = 99;
			try{
				choice = Integer.parseInt(choiceString);
			} catch(Exception e){
				
			}
			switch(choice) {
			case 1:				
				System.out.println("Creating customer.");
				String name = InputUtility.getValidName(sc);
				
				String email = InputUtility.getValidEmail(sc);

				String number = InputUtility.getValidPhoneNumber(sc);
				
				bops.createCustomer(new CustomerDTO(0, name, email, number));
				
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 2:
				System.out.println("Creating bank account.");
				int customerId = InputUtility.getValidCustomerId(sc, dbc);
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
					bops.createAccount(newAccount);
					break;
				case CURRENT:
					System.out.println("Enter starting balance: ");
					starterBalance = InputUtility.getValidPositiveNumber(sc);
					
					newAccount = new CurrentAccount(0, customerId, starterBalance, LocalDate.now());
					bops.createAccount(newAccount);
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
				bops.viewCustomerDetails();
				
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
				
				bops.depositMoney(accountToDeposit, toDeposit);
				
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
				bops.withdrawMoney(accountToWithdraw, toWithdraw);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 6:
				System.out.println("Checking account balance.");
				long accountNumber = InputUtility.getValidAccountNumber(sc, dbc);
				if(accountNumber < 0) {
					break;
				}
				bops.checkAccountBalance(accountNumber);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 7:
				System.out.println("Transferring money.");
				
				long accountNumber1 = 0;
				long accountNumber2 = 0;
				
				while(accountNumber1 == accountNumber2 ) {
					System.out.println("Enter the account the transfer will be From.");
					accountNumber1 = InputUtility.getValidAccountNumber(sc, dbc);
					if(accountNumber1 < 0) {
						break;
					}
					System.out.println("Enter the account the transfer will be To.");
					accountNumber2 = InputUtility.getValidAccountNumber(sc, dbc);
					if(accountNumber2 < 0) {
						break;
					}
					if(accountNumber1 == accountNumber2) {
						System.out.println("Accounts on either side of the transfer must be distinct. Please try again.");
					}
				}
				if(accountNumber1 < 0 || accountNumber2 < 0) {
					break;
				}
				
				
				double toTransfer = InputUtility.getValidTransfer(sc, dbc, accountNumber1, accountNumber2);
				if(toTransfer < 0) {
					break;
				}
				
				bops.transferMoney(accountNumber1, accountNumber2, toTransfer);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 8:
				System.out.println("Viewing transaction history.");
				
				long accountToView = InputUtility.getValidAccountNumber(sc, dbc);
				
				bops.viewTransactionHistory(accountToView);
				
				System.out.println("Press enter to continue to the main menu.");
				sc.nextLine();
				break;
			case 9:
				System.out.println("Exiting");
				rootLogger.info("Main program ended.");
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
