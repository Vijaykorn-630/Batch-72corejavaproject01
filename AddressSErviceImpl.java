package com.vcube.AddressService.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.AddressService.Entity.AddressService;
import com.vcube.AddressService.Repo.Addressrepo;
import com.vcube.AddressService.Responce.AddressResponce;

@Service
public class AddressSErviceImpl {
	@Autowired
	Addressrepo addressrepo;
	@Autowired
	ModelMapper mapper;
	public AddressResponce FindAddressEmployeeById(Integer id){
		AddressService Addressservice= addressrepo.findById(id).get();
		return mapper.map(Addressservice,AddressResponce.class);
		
	}
	
	
	

}
