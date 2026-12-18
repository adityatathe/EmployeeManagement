package com.emp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.emp.dao.HomeDAO;
import com.emp.entity.Employee;

import jakarta.websocket.server.ServerEndpoint;

@Service
public class HomeService {

	@Autowired
	private HomeDAO homedao;
	

    // Business Logic: Get All Employees
    public List<Employee> getAllEmployee() {

        List<Employee> employees = homedao.getAllEmployees();

        if (employees == null || employees.isEmpty()) {
            throw new RuntimeException("No Employees Found!");
        }

        return employees;
    }
    
    public Employee getEmployeeById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid Employee ID");
        }

        Employee emp = homedao.getEmployeeById(id);

        if (emp == null) {
            throw new RuntimeException("Employee Not Found!");
        }

        return emp;
    }
    
    public String registerUser(Employee emp) {

        // Business Logic: Validate Employee Details

        if (emp == null) {
            throw new IllegalArgumentException("Employee details cannot be null");
        }

        if (emp.getName() == null || emp.getName().isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }

        if (emp.getEmail() == null || emp.getEmail().isBlank()) {
            throw new IllegalArgumentException("Employee email is required");
        }

        if (emp.getNumber() == null || emp.getNumber().isBlank()) {
            throw new IllegalArgumentException("Employee number is required");
        }

        if (emp.getSal() < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        // Call DAO layer
        boolean result = homedao.registerUser(emp);

        if (result) {
            return "Successfull Registration";
        }

        throw new RuntimeException("Employee registration failed");
    }
    
    
    public boolean updateEmployee(Employee emp) {

        // Validate Employee Object
        if (emp == null) {
            throw new IllegalArgumentException("Employee details cannot be null");
        }

        if (emp.getId() <= 0) {
            throw new IllegalArgumentException("Invalid Employee ID");
        }

        if (emp.getName() == null || emp.getName().isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }

        if (emp.getEmail() == null || emp.getEmail().isBlank()) {
            throw new IllegalArgumentException("Employee email is required");
        }

        if (emp.getNumber() == null || emp.getNumber().isBlank()) {
            throw new IllegalArgumentException("Employee number is required");
        }

        if (emp.getSal() < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        // Check whether employee exists
        Employee existingEmployee = homedao.getEmployeeById(emp.getId());

        if (existingEmployee == null) {
            throw new RuntimeException("Employee not found!");
        }

        // Call DAO to update employee
        boolean result = homedao.updateEmployee(emp);

        if (result) {
            return true;
        }
        else {
        	 throw new RuntimeException("Employee update failed");
        }
        
       
    }
    
    
 // Delete Employee By ID
    public boolean deleteEmployee(int id) {

        // Validate Employee ID
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid Employee ID");
        }

        // Check whether employee exists
        Employee emp;

        try {
            emp = homedao.getEmployeeById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new RuntimeException("Employee not found with ID: " + id);
        }

        // Call DAO layer
        boolean result = homedao.deleteEmployee(id);

        if (result) {
            return true;
        }

        throw new RuntimeException("Employee deletion failed");
    }
}
