package com.hcl.javabasedannotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConifg {
	
	@Bean("gs1")
	public GreetingServiceImpl getGs1() {
		GreetingServiceImpl gs1=new GreetingServiceImpl("john");
		
		return gs1;
	}
	
	@Bean("gs2")
	public GreetingServiceImpl getGs2() {
		GreetingServiceImpl gs2=new GreetingServiceImpl();
		gs2.setName("arjun");
		return gs2;
	}
}
