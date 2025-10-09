package com.practice.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.practice.model.Student;

public class Test {
	
	public static void main(String[] args) {
		
		ApplicationContext container = new ClassPathXmlApplicationContext("/com/practice/resources/applicationContext.xml");
		
		Student stdObj = (Student) container.getBean("stdObj");
		
		System.out.println(stdObj);
	}
}
