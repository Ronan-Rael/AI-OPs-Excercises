package com.banking.utility;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.banking.database.DatabaseConnection;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidCustomerException;
import com.banking.model.AccountType;
import com.banking.model.SavingsAccount;

public class InputUtility {
	
	public static String getValidName(Scanner sc) {
	    while (true) {
	        System.out.println("Enter customer name: ");
	        String name = sc.nextLine().trim();

	        if (name.isEmpty()) {
	            System.out.println("Invalid name. Name cannot be empty.");
	            continue;
	        }

	        // Allows Unicode letters plus common name punctuation.
	        if (name.matches("^[\\p{L} .'-]+$")) {
	            return name;
	        }

	        System.out.println("Invalid name. Use letters, spaces, apostrophes, periods, hyphens, or parentheses.");
	    }
	}
	
	public static String getValidPhoneNumber(Scanner sc) {
		String number;
		while (true) {
		    System.out.println("Enter customer phone number: ");
		    number = sc.nextLine().trim();

		    String digits = number.replaceAll("\\D", "");
		    boolean validFormat = number.matches(
		            "^\\+?[0-9][0-9() .-]*[0-9]$"
		    );

		    if (validFormat && digits.length() >= 10) {
		        return number;
		    }
		    System.out.println("Invalid phone number. Enter at least 10 digits, using optional dashes or a country code.");
		}
		
	}
	
	public static int getValidCustomerId(Scanner sc, DatabaseConnection dbc) {
		int customerId;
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
			
			if((customerId < 0)) {
				return customerId;
			}
			try {
				dbc.getCustomer(customerId);
				return customerId;
			} catch(InvalidCustomerException e) {
				System.out.println("Customer could not be fetched. Try again, or enter -1 as an ID to exit.");
			}
			
		}
	}
	
	public static String getValidEmail(Scanner sc) {
		String email;
		while (true) {
		    System.out.println("Enter customer email: ");
		    email = sc.nextLine().trim();

		    if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
		        return email;
		    }
		    System.out.println("Invalid email format. Please try again.");
		}
	}
	
	public static double getValidPositiveNumber(Scanner sc) {
	    while (true) {
	        String balance = sc.nextLine().trim();

	        if (balance.matches("^\\d{1,12}(\\.\\d{1,2})?$")) {
	            String digitsOnly = balance.replace(".", "");

	            if (digitsOnly.length() <= 12) {
	                try {
	                    return Double.parseDouble(balance);
	                } catch (NumberFormatException e) {
	                    // Continue to the validation prompt.
	                }
	            }
	        }

	        System.out.println(
	            "Invalid number. Enter up to 12 digits total with no more than 2 decimal places."
	        );
	    }
	}
	
	public static double getValidNumber(Scanner sc) {
	    while (true) {
	        String balance = sc.nextLine().trim();

	        if (balance.matches("^-?\\d{1,12}(\\.\\d{1,2})?$")) {
	            String digitsOnly = balance.replace(".", "");

	            if (digitsOnly.length() <= 12) {
	                try {
	                    return Double.parseDouble(balance);
	                } catch (NumberFormatException e) {
	                    // Continue to the validation prompt.
	                }
	            }
	        }

	        System.out.println(
	            "Invalid number. Enter up to 12 digits total with no more than 2 decimal places."
	        );
	    }
	}
	
	public static double getValidSavingsBalance(Scanner sc) {
		double balance;
		while(true) {
			balance = getValidNumber(sc);
			if(balance >= 100.0) {
				return balance;
			}
			System.out.println("The minimum balance of a Savings account is 100.00. Please enter a valid initial balance.");
		}
	}
	
	public static AccountType getValidAccountType(Scanner sc) {
		while(true) {
			System.out.println("Enter account type: ");
	        String atString = sc.nextLine().trim().toUpperCase();
	        
	        if(atString.equals("SAVINGS")) {
	        	return AccountType.SAVINGS;
	        }
	        else if(atString.equals("CURRENT")) {
	        	return AccountType.CURRENT;
	        }
	        System.out.println("Valid account types are Savings and Current. Please input a valid account type.");
		}
	}
	
	public static long getValidAccountNumber(Scanner sc, DatabaseConnection dbc) {
		long accountToDeposit;
		while(true) {
			while(true) {
				try {
					System.out.println("Enter account number:");
					accountToDeposit = sc.nextInt();
					sc.nextLine();
					break;
				} catch(InputMismatchException e) {
					System.out.println("Please input a valid integer for account number.");
					sc.nextLine();
				}
			}
			
			if((accountToDeposit < 0)) {
				return accountToDeposit;
			}
			try{
				dbc.getAccount(accountToDeposit);
				return accountToDeposit;
			} catch(InvalidAccountException e){
				System.out.println("Account could not be fetched. Try again, or enter -1 as an ID to exit.");
			}
		}
	}
	
	public static boolean checkValidDepositValue(DatabaseConnection dbc, long accountToDeposit, double toDeposit) {
		return toDeposit + dbc.getAccountBalance(accountToDeposit) < 9999999999.99;
	}
	
	public static double getValidDeposit(Scanner sc, DatabaseConnection dbc, long accountToDeposit) {
		double toDeposit;
		while(true) {				
			System.out.println("Enter a non-negative amount to deposit, or a negative amount to quit.");
		
			toDeposit = InputUtility.getValidNumber(sc);
			if(toDeposit < 0 || checkValidDepositValue(dbc, accountToDeposit, toDeposit)) {
				break;
			}
			else {
				System.out.println("Added value would cause account to exceed maximum allowed balance.");
			}
		}
		return toDeposit;
	}
	
	public static boolean checkValidWithdrawlValue(DatabaseConnection dbc, long accountToWithdraw, double toWithdraw) {
		double minValue = 0.0;
		if(dbc.getAccountType(accountToWithdraw) == AccountType.CURRENT) {
			minValue = SavingsAccount.minimumBalance;
		}
		return dbc.getAccountBalance(accountToWithdraw) - toWithdraw >= minValue;
	}
	
	public static double getValidWithdrawl(Scanner sc, DatabaseConnection dbc, long accountToWithdraw) {
		double toWithdraw;
		while(true) {				
			System.out.println("Enter a non-negative amount to withdraw from account " + accountToWithdraw +", or a negative amount to quit.");
		
			toWithdraw = InputUtility.getValidNumber(sc);
			
			if(toWithdraw < 0 || checkValidWithdrawlValue(dbc, accountToWithdraw, toWithdraw)) {
				return toWithdraw;
			}
			System.out.println("Deposit would cause account to go below minimum allowed balance.");
		}
	}
	
	public static double getValidTransfer(Scanner sc, DatabaseConnection dbc, long accountFrom, long accountTo) {
		double toTransfer;
		
		while(true) {
			System.out.println("Enter a non-negative amount to transfer, or a negative amount to quit.");
			toTransfer = InputUtility.getValidNumber(sc);
			
			if(toTransfer < 0) {
				return toTransfer;
			}
			if(!checkValidWithdrawlValue(dbc, accountFrom, toTransfer)) {
				System.out.println("Withdrawl would cause account " + accountFrom + " to go below minimum allowed balance.");
				continue;
			}
			if(!checkValidDepositValue(dbc, accountTo, toTransfer)) {
				System.out.println("Deposit would cause account " + accountTo + " to go above maximum allowed balance.");
				continue;
			}
			return toTransfer;
		}
	}

}