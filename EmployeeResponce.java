package com.vcube.EmployeeService.Responce;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EmployeeResponce {

	Integer id;
	String name;
	String city;
	Double salary;
	private AddressResponce addressreponce;

}
