package com.myexception.custom;

public class Employee {
	int id;
	String name;
	double salary;
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	Employee(int id, String name, double salary) throws InvalidSalaryException{
		this.id = id;
		this.name = name;
		if(salary < 0) {
			throw new InvalidSalaryException("You may not enter a salary less than 0");
		}
		this.salary = salary;
	}
}
