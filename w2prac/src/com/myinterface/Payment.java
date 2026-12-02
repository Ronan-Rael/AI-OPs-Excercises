package com.myinterface;

public interface Payment {
	//double mintPayment;
	// Variables declared inside interfaces must be initialized and FINAL
	final double mintPayment = 1000;
	public void pay(double amount);
	public void show();
}
