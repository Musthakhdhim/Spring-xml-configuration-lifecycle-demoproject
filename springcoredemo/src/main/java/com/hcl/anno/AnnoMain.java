package com.hcl.anno;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AnnoMain {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("anno.xml");
		
		Car car=(Car)context.getBean("car");
		
		System.out.println(car.getName()+" : "+car.getModel());
		
		User user=(User)context.getBean("user");
		
		System.out.println(user.getUsername()+" has a "+ user.getCar());
	}
}

