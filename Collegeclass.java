package com.vcube.Collegemanagementservice.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.Collegemanagementservice.Model.Collgemodel;
import com.vcube.CollegemanagementserviceRepo.Collegerepo;

@Service
public class Collegeclass implements CollegeService {
	@Autowired
	Collegerepo collegerepo;

	@Override
	public Collgemodel CreateCollge(Collgemodel collgemodel) {
		return collegerepo.save(collgemodel);
	}

	@Override
	public List<Collgemodel> getAllCollege() {
		return collegerepo.findAll();
	}

}
