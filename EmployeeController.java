package com.vcube.EmployeeService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.EmployeeService.Responce.EmployeeResponce;
import com.vcube.EmployeeService.Service.EmployeeServiceImpl;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeServiceImpl employeeservice;

	@GetMapping("/getemp/{id}")
	EmployeeResponce getEmployee(@PathVariable Integer id) {
		return employeeservice.getEmployeeByid(id);

	}

}
