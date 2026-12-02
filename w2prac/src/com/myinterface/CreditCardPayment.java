package com.myinterface;

public class CreditCardPayment implements Payment{
	public void pay(double amount) {
		System.out.println("You have paid " + amount);
	}
	public void show() {
		
	}
}
