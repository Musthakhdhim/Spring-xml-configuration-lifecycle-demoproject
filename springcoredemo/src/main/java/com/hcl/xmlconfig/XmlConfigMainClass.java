package com.hcl.xmlconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XmlConfigMainClass {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("spr-xmlconfig.xml");
		GreetingService gservice1=(GreetingService)context.getBean("gs1");
		System.out.println(gservice1.sayhello());
		
		GreetingService gservice2=(GreetingService)context.getBean("gs1");
		System.out.println(gservice2.sayhello());
		
		
		System.out.println(gservice1.hashCode());
		System.out.println(gservice2.hashCode());
	}
}
