package com.hcl.comp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CompMainClass {
	public static void main(String[] args) {
//		ApplicationContext context=new ClassPathXmlApplicationContext("spr-comp.xml");
		
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext();
		context.getEnvironment().setActiveProfiles("prod");
		context.setConfigLocation("spr-comp.xml");
		context.refresh();

		
		VehicleService service=(VehicleService)context.getBean("vehicleService");
		service.startJourney();
	}
}
