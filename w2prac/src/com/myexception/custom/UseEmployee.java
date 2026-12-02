package com.myexception.custom;

public class UseEmployee {

	public static void main(String[] args) {
		Employee e1;
		try {
			e1 = new Employee(101, "Alice", -45000.25);
			System.out.println(e1);
		} catch (InvalidSalaryException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
