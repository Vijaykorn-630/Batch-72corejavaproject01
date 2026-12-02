package com.vcube.Collegemanagementservice.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "student72")
@Getter
@Setter
public class Studentmodel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	String name;
	String branchname;
	Integer Studentrollno;
	Double fee;

	@ManyToOne
	@JoinColumn(name = "Collge_id")
	private Collgemodel collegemodel;
}
