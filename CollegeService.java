package com.vcube.Collegemanagementservice.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vcube.Collegemanagementservice.Model.Collgemodel;

@Service
public interface CollegeService {
	
	
	

	Collgemodel CreateCollge(Collgemodel collgemodel);
	List<Collgemodel> getAllCollege();
	

}
