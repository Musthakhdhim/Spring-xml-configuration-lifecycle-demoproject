package com.hcl.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Student {//implements InitializingBean, DisposableBean{
	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

//	@Override
//	public void destroy() throws Exception {
//		System.out.println("from destroy");
//	}
//
//	@Override
//	public void afterPropertiesSet() throws Exception {
//		System.out.println("fomr inintializing bean");
//	}
	
	@PostConstruct
	public void initial() {
		System.out.println("from post construct");
	}
	
	@PreDestroy
	public void destoyMethod() {
		System.out.println("from pre destroy");
	}

}
