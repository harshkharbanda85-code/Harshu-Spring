package com.learning.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
//import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
//@NoArgsConstructor

public class Employee {
	
	private int id;
	private String name,gender;
	private int salary;
	
	
	private Address address;
	
	// Collection Dependency Injection 
	private List<Integer> list;
	private Set<Integer> set;
	private Map<Integer,String> map;
	
	public Employee()
	{
		System.out.println("Employee.Employee()");
	}
	
}
