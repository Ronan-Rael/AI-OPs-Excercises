package com.banking.utility;
import java.util.Scanner;
import com.banking.model.AccountType;

public class InputUtility {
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
	
	public static double getValidNumber(Scanner sc) {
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
	
	public static double getValidSavingsBalance(Scanner sc) {
		double balance;
		while(true) {
			balance = getValidNumber(sc);
			if(balance >= 100.0) {
				return balance;
			}
			System.out.println("The balance of a Savings account is 100.00. Please enter a valid initial balance.");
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
	
	
}
