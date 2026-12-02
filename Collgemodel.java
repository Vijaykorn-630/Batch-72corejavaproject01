package com.vcube.Collegemanagementservice.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "college72")
@Getter
@Setter
public class Collgemodel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	Integer id;
	String name;
	String location;
	String collegecode;

}
