package com.cts;

import com.cts.service.*;
import com.cts.repository.*;
import com.cts.model.*;

public class UseEmployee {

	public static void main(String[] args) {
		EmployeeRepositoryImpl empRepo = new EmployeeRepositoryImpl();
		EmployeeService empService = new EmployeeService(empRepo);
		
		Employee e1 = new Employee(1L, "Malcom", "Trainee", 20.0);
		Employee e2 = new Employee(2L, "Malcom II", "Trainee", 20.0);
		
		empService.saveEmployee(e1);
		empService.saveEmployee(e2);
		
		Employee[] emps = empService.getAllEmployees();
		
		for(Employee emp : emps) {
			System.out.println(emp);
		}
	}

}
