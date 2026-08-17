package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		ApplicationContext ioc = new ClassPathXmlApplicationContext("application-context.xml");
		
		System.out.println("<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>");
		
		Employee bean =ioc.getBean("emp2",Employee.class);
				System.out.println(bean);
				
//    	 Employee bean2 =ioc.getBean("emp2",Employee.class);
//	       	System.out.println(bean2);
//		
		
	}

}
