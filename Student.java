package com.vcube.studentspapp02;

public class Student {
	int stid;
	String stname;
	int stage;
	
	public Student(int stid, String stname, int stage) {
		super();
		this.stid = stid;
		this.stname = stname;
		this.stage = stage;
	}
	public Student() {
		System.out.println("no arg constructor");
	}
	public int getStid() {
		return stid;
	}
	public void setStid(int stid) {
		this.stid = stid;
	}
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
	public int getStage() {
		return stage;
	}
	public void setStage(int stage) {
		this.stage = stage;
	}
	
	
	
	
	
	

}
