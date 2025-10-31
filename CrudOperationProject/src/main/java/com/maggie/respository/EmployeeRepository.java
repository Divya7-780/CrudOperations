package com.maggie.respository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.maggie.model.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
