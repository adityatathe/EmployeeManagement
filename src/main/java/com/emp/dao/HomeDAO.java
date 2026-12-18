package com.emp.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.emp.entity.Employee;
@Repository
public class HomeDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;
    // Add a new employee
    public boolean registerUser(Employee employee) {

    	   Object[] args = {
    		        employee.getName(),
    		        employee.getNumber(),
    		        employee.getEmail(),
    		        employee.getDepartment(),
    		        employee.getDesignation(),
    		        employee.getAddress(),
    		        employee.getSal()
    		    };
    	   
    	int result=jdbcTemplate.update("INSERT INTO employees "
                + "(name, number, email, department, designation, address, sal) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)",args);
    	if(result==1) {
    		System.out.println("success");
    	}
    	else {
    		System.out.println("failed");
    	}
    	
    	
	return true;
    }
	
	
	  // Get all employees
    public List<Employee> getAllEmployees() {
    	  List<Employee> employees=jdbcTemplate.query("select * from employees order by id desc",new BeanPropertyRowMapper<>(Employee.class));

return employees;
    }

   
    // Get a specific employee by ID
    public Employee getEmployeeById(int id) {
    	try {
    		Employee employee=jdbcTemplate.queryForObject("select * from employees where id =?",
    				 new BeanPropertyRowMapper<>(Employee.class),id);
    		return employee;
    	}
    	catch(Exception e) {
    		return null;
    	}
    	
    }
    
    

    // Update employee
    public boolean updateEmployee(Employee employee) {

        Object[] args = {
            employee.getName(),
            employee.getNumber(),
            employee.getEmail(),
            employee.getDepartment(),
            employee.getDesignation(),
            employee.getAddress(),
            employee.getSal(),
            employee.getId()
        };

        int result = jdbcTemplate.update(
            "UPDATE employees SET name=?, number=?, email=?, department=?, "
            + "designation=?, address=?, sal=? WHERE id=?",
            args
        );

        if (result == 1) {
           return true;
            
        } else {
           return false;
            
        }
    }
    
  //Delete employee by ID
    public boolean deleteEmployee(int id) {

      int result = jdbcTemplate.update(
          "DELETE FROM employees WHERE id = ?",
          id
      );

      if (result == 1) {
         // System.out.println("Employee deleted successfully");
          return true;
      } else {
          //System.out.println("Employee deletion failed");
          return false;
      }
    }
    }
