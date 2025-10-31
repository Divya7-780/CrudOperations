package com.maggie.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.maggie.model.Employee;
import com.maggie.service.EmployeeService;

@Component
class EmployeeRunner implements CommandLineRunner  {

	 private final EmployeeService service;

	    public EmployeeRunner(EmployeeService service) {
	        this.service = service;
	    }
	@Override
	public void run(String... args) throws Exception {
		
		 System.out.println("=== CREATE ===");
	        service.addEmployee(new Employee("Divya", "IT", 50000.0));
	        service.addEmployee(new Employee("Rahul", "HR", 45000.0));

	        System.out.println("\n=== READ ALL ===");
	        service.getAllEmployees().forEach(System.out::println);

	        System.out.println("\n=== READ ONE ===");
	        System.out.println(service.getEmployeeById(1L));

	        System.out.println("\n=== UPDATE ===");
	        Employee updated = service.updateEmployee(1L, 60000.0);
	        System.out.println("Updated Employee: " + updated);

	        System.out.println("\n=== DELETE ===");
	        service.deleteEmployee(2L);

	        System.out.println("\n=== FINAL EMPLOYEE LIST ===");
	        service.getAllEmployees().forEach(System.out::println);	
	
	}

}
