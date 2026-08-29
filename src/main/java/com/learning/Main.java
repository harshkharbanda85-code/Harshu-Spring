package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Address1;
import com.learning.model.Employee;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		ApplicationContext ioc = new AnnotationConfigApplicationContext("com.learning");
		
		System.out.println("<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>");
		
		Employee bean =ioc.getBean("employee",Employee.class);
				System.out.println(bean);
				
		System.out.println("<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>");
				
				
		Address1 address = ioc.getBean(Address1.class);
		System.out.println(address);
				
	}

}
