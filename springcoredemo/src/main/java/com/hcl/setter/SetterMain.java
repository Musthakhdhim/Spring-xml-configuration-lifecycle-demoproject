package com.hcl.setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class SetterMain {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("setter.xml");
		
		Car car=(Car) context.getBean("carr");
		
		System.out.println(car.getName()+" : "+car.getModel());
		
		User user=(User) context.getBean(User.class);
		
		System.out.println(user.getUsername()+" has a "+ user.getCar());
	}
}
