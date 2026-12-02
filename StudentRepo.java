package com.vcube.CollegemanagementserviceRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.Collegemanagementservice.Model.Studentmodel;

public interface StudentRepo  extends JpaRepository<Studentmodel, Integer>{
	
	

}
