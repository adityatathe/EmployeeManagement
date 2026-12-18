package com.emp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.emp.entity.Employee;
import com.emp.service.HomeService;

@RestController
public class HomeController {
	@Autowired
	private HomeService homeservice;
	@RequestMapping(value="/getAllEmployee",method =RequestMethod.GET)
	public String getAllEmployee() {
		List<Employee> emp= homeservice.getAllEmployee();
		for(Employee e:emp) {
			System.out.println(e);
		}
		return "Data Retrieval Succesfull";
	}
}
