package com.maggie.service;

import org.springframework.stereotype.Service;

import com.maggie.model.Employee;
import com.maggie.respository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Employee addEmployee(Employee emp) {
        return repo.save(emp);
    }

    // READ - all
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // READ - one
    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public Employee updateEmployee(Long id, Double newSalary) {
        Employee emp = repo.findById(id).orElse(null);
        if (emp != null) {
            emp.setSalary(newSalary);
            return repo.save(emp);
        }
        return null;
    }

    // DELETE
    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }

	
}
