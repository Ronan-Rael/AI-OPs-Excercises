package com.fp;

@FunctionalInterface
public interface MyInterface {
	// By default a public static final variable
	int count = 10;
	public double getInterestTotal();
	//public void display();
	default void show() {
		System.out.println("I am a default method in interface.");
	};
	static void print() {
		System.out.println("Count: " + count);
	}
}
