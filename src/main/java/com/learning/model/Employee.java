package com.learning.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Component
//@AllArgsConstructor
//@NoArgsConstructor

public class Employee {
	
	private int id = 1;
	private String name = "Harsh",gender ="male";
	private int salary = 44564;
	
	
	private Address add;
	
	public Employee()
	{
		System.out.println("Employee.Employee()");
	}
	
	public void setName(String name) {
		this.name = name;
		System.out.println("Employee.setName()");
	}

	@Autowired
	public void seAddress(Address add) {
		this.add = add;
		System.out.println("Employee.setAddress()");
	}

	public Employee(int id, String name, String gender, int salary, Address add) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
		this.add = add;
		System.out.println("Employee.Employee(4)");
	}

	
}
