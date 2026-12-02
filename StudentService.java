package com.vcube.Collegemanagementservice.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.vcube.Collegemanagementservice.Model.Studentmodel;

@Service
public interface StudentService {

	Studentmodel CreateStudent(Studentmodel studentmodel);

	Studentmodel getStudentbyid(Integer id);

	Studentmodel updateStudentinfo(@RequestBody Studentmodel studentmodel, @PathVariable Integer id);

	void deleteStudentinfo(Integer id);

}
