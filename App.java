package com.vcube.studentspapp02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		Student s=(Student)context.getBean("std");
		System.out.println(s.getStid());
		System.out.println(s.getStname());
		System.out.println(s.getStage());
		Student s1=(Student)context.getBean("std1");
		System.out.println(s1.getStid());
		System.out.println(s1.getStname());
		System.out.println(s1.getStage());
		System.out.println("Hello World!");
	}
}
