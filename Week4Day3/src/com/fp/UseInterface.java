package com.fp;

public class UseInterface implements MyInterface, YourInterface{
	public static void main() {
		UseInterface ui = new UseInterface();
		System.out.println(ui.getInterestTotal());
		ui.show();
		System.out.println(ui.count);
		MyInterface.print();
		ui.printInterestTotal();
//		ui.display();
	}

	@Override
	public double getInterestTotal() {
		// TODO Auto-generated method stub
		return 5.5;
	}

	@Override
	public void printInterestTotal() {
		// TODO Auto-generated method stub
		System.out.println("5.5%");
	}

//	@Override
//	public void display() {
//		// TODO Auto-generated method stub
//		System.out.println("Welcome to CitiBank");
//	}
}
