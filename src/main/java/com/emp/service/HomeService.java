package com.emp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
}
