package com.vcube.AddressService.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AddressConfig {
	@Bean
	ModelMapper getModelMapper() {
		return  new ModelMapper();
	}

}
