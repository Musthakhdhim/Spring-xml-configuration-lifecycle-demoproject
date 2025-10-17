package com.hcl.javabasedannotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

public class GreetingServiceImpl implements GreetingService{

	String name;
	
	
	
	public GreetingServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}


	public GreetingServiceImpl(String name) {
		super();
		this.name = name;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	@Override
	public String sayhello() {
		return "hello "+name;
	}

}
