package com.vcube.Collegemanagementservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Collegemanagementservice.Model.Collgemodel;
import com.vcube.Collegemanagementservice.Service.CollegeService;

@RestController
public class Collgecontroller {
	@Autowired
	CollegeService collegeService;

	@GetMapping("/home")
	String home() {
		return "WELCMOE COLLEGE OF TEC ";
	}

	@PostMapping("/crEx")
	Collgemodel CreateCollge(@RequestBody Collgemodel collegemodel) {
		return collegeService.CreateCollge(collegemodel);
	}

	@GetMapping("/getEx")
	List<Collgemodel> getAllCollege() {
		return collegeService.getAllCollege();

	}

}
