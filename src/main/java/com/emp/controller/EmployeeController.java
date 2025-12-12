package com.emp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emp.model.Employee;
import com.emp.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {


	    private final EmployeeRepository employeeRepository;

	    public EmployeeController(EmployeeRepository employeeRepository) {
	        this.employeeRepository = employeeRepository;
	    }

	    @GetMapping
	    public List<Employee> getAllEmployees() {
	        return employeeRepository.findAll(); 
	    }

	    @PostMapping
	    public Employee createEmployee(@RequestBody Employee employee) {
	        return employeeRepository.save(employee);
	    }

	    @GetMapping("/{id}")
	    public Employee getEmployeeById(@PathVariable Long id) {
	        return employeeRepository.findById(id).orElse(null);
	    }

	    @PutMapping("/{id}")
	    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
	        return employeeRepository.findById(id)
	                .map(emp -> {
	                    emp.setName(updatedEmployee.getName());
	                    emp.setEmail(updatedEmployee.getEmail());
	                    emp.setDepartment(updatedEmployee.getDepartment());
	                    return employeeRepository.save(emp);
	                }).orElse(null);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteEmployee(@PathVariable Long id) {
	        employeeRepository.deleteById(id);
	        return "Employee deleted successfully!";
	    }
	}

