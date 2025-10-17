package com.hcl.comp;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Primary
@Profile("dev")
public class Bike implements Vehicle{

	@Override
	public void drive() {
		System.out.println("driving a bike");
	}

}
