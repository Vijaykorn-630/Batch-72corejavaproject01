package com.vcube.AddressService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.AddressService.Responce.AddressResponce;
import com.vcube.AddressService.Service.AddressSErviceImpl;

@RestController
public class AddressController {
	@Autowired
	AddressSErviceImpl addressserviceiml;
	@GetMapping("/add/{id}")
	ResponseEntity<AddressResponce> getAddress(@PathVariable Integer id){
		AddressResponce addressresponce= addressserviceiml.FindAddressEmployeeById(id);
		return ResponseEntity.status(HttpStatus.OK).body(addressresponce) ;
		
	}
	
	

}
