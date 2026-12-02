package com.abstractemp;

public class PermanentEmployee extends Employee {
	private double bonus;
	
	public PermanentEmployee(int id, String name, double salary) {
		super(id, name, salary);
	}

	@Override
	double calculateSalary() {
		return salary + bonus;
	}
}
