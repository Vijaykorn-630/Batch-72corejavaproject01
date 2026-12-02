package com.vcube.Vijaysecurity.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Vijaycontroller {
	@GetMapping("/home")
	public String home() {
		return "Welcome to Home Page";
	}

	@GetMapping("/public")
	public String publicPage() {
		return "This is Public Page";
	}

	@GetMapping("/admin/dashboard")
	public String admin() {
		return "Welcome Admin";
	}
	  @GetMapping("/user/dashboard")
	    public String student() {
	        return "WELCOME STUDENT DASHBOARD";
	    }

	@GetMapping("/hell")
	String hello() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		System.out.println(auth.getName());

		System.out.println(auth.getAuthorities());

		System.out.println(auth.isAuthenticated());

		return "WELCOME TO AN SECURITY DEPARTMENT";
	}
}
