package com.hcl.javabasedannotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class JavaBasedAnnotationConfigMainClass {
	public static void main(String[] args) {
		
		AbstractApplicationContext context=new AnnotationConfigApplicationContext(AppConifg.class);
		GreetingService gservice1=(GreetingService)context.getBean("gs1");
		System.out.println(gservice1.sayhello());
		
		GreetingService gservice2=(GreetingService)context.getBean("gs2");
		System.out.println(gservice2.sayhello());
		
		
		System.out.println(gservice1.hashCode());
		System.out.println(gservice2.hashCode());
	}
}
