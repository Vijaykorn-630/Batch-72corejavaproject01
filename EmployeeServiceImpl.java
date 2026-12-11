package com.vcube.EmployeeService.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.vcube.EmployeeService.Entity.EmployeeService;
import com.vcube.EmployeeService.Repo.EmployeeRepo;
import com.vcube.EmployeeService.Responce.AddressResponce;
import com.vcube.EmployeeService.Responce.EmployeeResponce;

@Service
public class EmployeeServiceImpl {
	@Autowired
	RestTemplate resttemplate;
	@Autowired
	EmployeeRepo employeerepo;
	@Autowired
	ModelMapper mapper;

	public EmployeeResponce getEmployeeByid(Integer id) {
		EmployeeService empservice = employeerepo.findById(id).get();
		AddressResponce addresponce = resttemplate.getForObject("http://localhost:1820/add/{id}",
				AddressResponce.class, id);
		EmployeeResponce empresponce = mapper.map(empservice, EmployeeResponce.class);
		empresponce.setAddressreponce(addresponce);

		return empresponce;

	}

}
