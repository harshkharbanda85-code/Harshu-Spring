package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		ApplicationContext ioc = new ClassPathXmlApplicationContext("inner-bean.xml");
		
		System.out.println("<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>");
		
		Employee bean =ioc.getBean("emp1",Employee.class);
				System.out.println(bean);
				
//   	 Employee bean2 =ioc.getBean("emp1",Employee.class);
//	       	System.out.println(bean2);
//		
//	        
//	       	Employee bean3 =ioc.getBean("emp1",Employee.class);
//	       	System.out.println(bean3);
//		
	}

}
