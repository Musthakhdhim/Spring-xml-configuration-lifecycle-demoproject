package com.hcl.annotationconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AnnotationConfigMainClass {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("annotation-config.xml");
		GreetingService gservice1=(GreetingService)context.getBean("greetingServiceImpl");
		System.out.println(gservice1.sayhello());
		
		GreetingService gservice2=(GreetingService)context.getBean("greetingServiceImpl");
		System.out.println(gservice2.sayhello());
		
		
		System.out.println(gservice1.hashCode());
		System.out.println(gservice2.hashCode());
	}
}
