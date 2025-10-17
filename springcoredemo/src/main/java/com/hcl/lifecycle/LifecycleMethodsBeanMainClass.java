package com.hcl.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LifecycleMethodsBeanMainClass {
	public static void main(String[] args) {
		
		AbstractApplicationContext context=new ClassPathXmlApplicationContext("lifecycle.xml");
		
		Student student=(Student)context.getBean("student");
		
		System.out.println(student.getId());
		
		context.registerShutdownHook();
		
	}
}
