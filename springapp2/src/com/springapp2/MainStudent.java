package com.springapp2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainStudent {

	public static void main(String[] args) {
		
		
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		
		Student s=(Student)context.getBean("s2");
		
		
		System.out.println(s.getSid());
		System.out.println(s.getAddress());
		
		
		

	}

}
