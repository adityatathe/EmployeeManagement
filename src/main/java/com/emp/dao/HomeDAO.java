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
	  // Get all employees
    public List<Employee> getAllEmployees() {
    	  List<Employee> employees=jdbcTemplate.query("select * from employees order by id desc",new BeanPropertyRowMapper<>(Employee.class));

return employees;
    }

}
