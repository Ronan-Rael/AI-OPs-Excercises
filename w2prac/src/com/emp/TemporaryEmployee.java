package com.emp;

public class TemporaryEmployee extends Employee{
	private int workingDays;
	private double perDayRate;
	public TemporaryEmployee(int id, String name, int workingDays, double perDayRate) {
		super(id, name, 0, 0, true);
		this.workingDays = workingDays;
		this.perDayRate = perDayRate;
	}
	
	@Override
	public double getFinalSalary() {
		return workingDays * perDayRate;
	}
}
