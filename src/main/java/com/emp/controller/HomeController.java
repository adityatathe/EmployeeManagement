package com.emp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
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
	
	@RequestMapping(value="/getEmployeeById", method = RequestMethod.GET)
	public Employee getEmployeeById(@RequestParam int id) {
		Employee emp=homeservice.getEmployeeById(id);
		System.out.println(emp);
		return emp;
	}
	
	@RequestMapping(value="/registerUser",method=RequestMethod.POST)
	public String registerUser(@RequestBody Employee emp) {
		return homeservice.registerUser(emp);
		
	}
	
	@RequestMapping(value="/updateEmployee",method=RequestMethod.POST)
	public String updateEmployee(@RequestBody Employee emp) {
		boolean res=homeservice.updateEmployee(emp);
		if(res) {
			return "Succesfully Updated" ;
		}
		else{
			return "fail to update";
		}
	}
	
	@RequestMapping(value="/deleteEmployee",method=RequestMethod.POST)
	public String deleteEmployee(@RequestParam int id) {
		if(homeservice.deleteEmployee(id)) {
			return "deleted";
		}
		else {
			return "fail to delete";
			
		}
	}
}
