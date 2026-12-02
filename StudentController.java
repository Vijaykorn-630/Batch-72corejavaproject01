package com.vcube.Collegemanagementservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.Collegemanagementservice.Model.Studentmodel;
import com.vcube.Collegemanagementservice.Service.StudentService;

@RestController
public class StudentController {
	@Autowired
	StudentService studentService;

	@GetMapping("/hme")
	String home() {
		return "WELCOME STUDENT OF TEC";
	}

	@PostMapping("/CreEx")
	Studentmodel CreateStudent(@RequestBody Studentmodel studentmodel) {
		return studentService.CreateStudent(studentmodel);

	}

	@GetMapping("/getbyId/{id}")
	Studentmodel getStudentbyid(@PathVariable Integer id) {
		return studentService.getStudentbyid(id);
	}

	@PutMapping("/upid/{id}")

	Studentmodel updateStudentinfo(@RequestBody Studentmodel studentmodel, @PathVariable Integer id) {
		return studentService.updateStudentinfo(studentmodel, id);
	}

	@DeleteMapping("/del/{id}")
	String deleteStudentinfo(Integer id) {
		studentService.deleteStudentinfo(id);
		return "delete by id:"+id;

	}

}
