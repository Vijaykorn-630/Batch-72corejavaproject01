package com.vcube.Collegemanagementservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.vcube.Collegemanagementservice.Model.Studentmodel;
import com.vcube.CollegemanagementserviceRepo.StudentRepo;

@Service
public class Studentclass implements StudentService {
	@Autowired
	StudentRepo studentrepo;

	@Override
	public Studentmodel CreateStudent(@RequestBody Studentmodel studentmodel) {
		return studentrepo.save(studentmodel);
	}

	@Override
	public Studentmodel getStudentbyid(@PathVariable Integer id) {
		return studentrepo.findById(id).get();
	}

	@Override
	public Studentmodel updateStudentinfo( @RequestBody Studentmodel studentmodel,@PathVariable Integer id) {
		Studentmodel updateStudentinfodb = getStudentbyid(id);
		updateStudentinfodb.setBranchname(studentmodel.getBranchname());
		updateStudentinfodb.setCollegemodel(studentmodel.getCollegemodel());
		updateStudentinfodb.setName(studentmodel.getName());
		updateStudentinfodb.setStudentrollno(studentmodel.getStudentrollno());
		return studentrepo.save(updateStudentinfodb);
	}

	@Override
	public void deleteStudentinfo(Integer id) {
		 studentrepo.deleteById(id);
		 
	}

}
