package com.myinterface;

public class UsePayment {

	public static void main(String[] args) {
		CreditCardPayment ccp = new CreditCardPayment();
		
		ccp.pay(20);
		
		// Payment p1 = new Payment();
		// Cannot instantiate
		
		Payment p1 = new CreditCardPayment();
		// This is fine, however
		p1.pay(0);
		
		System.out.println(ccp.mintPayment);
		System.out.println(Payment.mintPayment);
		
		//ccp.mintPayment = 0;
		// Final values cannot be reassigned
	}

}
