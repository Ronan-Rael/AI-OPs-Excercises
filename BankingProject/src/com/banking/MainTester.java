package com.banking;
import java.util.HashSet;
import java.util.Scanner;

import com.banking.exception.InvalidCustomerException;
import com.banking.model.*;
import java.util.UUID;

public class MainTester {

	public static void main(String[] args) throws InvalidCustomerException{
		HashSet<Customer> customers = new HashSet<Customer>();
		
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
					+ "Enter your choice: ");
			int choice = sc.nextInt();
			sc.nextLine();
			System.out.println();
			switch(choice) {
			case 1:
				System.out.println("Creating customer.");
				System.out.println("Enter customer name: ");
				String name = sc.nextLine();
				System.out.println("Enter customer email: ");
				String email = sc.nextLine();
				System.out.println("Enter customer phone number: ");
				String number = sc.nextLine();
				
				Customer newCust = new Customer(UUID.randomUUID(), name, email, number);
				customers.add(newCust);
				break;
			case 2:
				System.out.println("Creating bank account.");
				System.out.println("Enter customer ID: ");
				UUID custID = UUID.fromString(sc.nextLine());
				if(!customers.contains(new Customer(custID, "", "", ""))) {
					throw new InvalidCustomerException("No such customer with ID " + custID);
				}
				break;
			case 3:
				System.out.println("Viewing customer details.");
				for(Customer c : customers) {
					System.out.println(c);
				}
				System.out.print("Press enter to continue. ");
				sc.nextLine();
				break;
			case 4:
				System.out.println("Depositing money.");
				break;
			case 5:
				System.out.println("Withdrawing money.");
				break;
			case 6:
				System.out.println("Checking account balance.");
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
