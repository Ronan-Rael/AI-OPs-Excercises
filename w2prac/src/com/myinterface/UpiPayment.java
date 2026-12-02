package com.myinterface;

public class UpiPayment implements Payment{

	public void pay(double amount) {
		System.out.println("You maid a UPI payment of: " + amount);
	}
	public void show() {
		
	}
	
}
