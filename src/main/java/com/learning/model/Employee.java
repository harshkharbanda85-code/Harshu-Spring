package com.learning.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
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
	
	@Autowired
	@Qualifier(value ="ad2")
	private AddInterface add;
	
	public Employee()
	{
		System.out.println("Employee.Employee()");
	}
	
	public void setName(String name) {
		this.name = name;
		System.out.println("Employee.setName()");
	}

	
	public void setAdd(AddInterface add) {
		this.add = add;
		System.out.println("Employee.setAddress()");
	}

	public Employee( AddInterface add) {
		this.add = add;
		System.out.println("Employee.Employee(4)");
	}

	
}
