package com.hcl.anno;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class User {

	@Value("john")
	private String username;

	@Autowired
	private Car car;

	public User() {
	}

	public User(String username, Car car) {
		super();

		this.username = username;
		this.car = car;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Car getCar() {
		return car;
	}

	public void setCar(Car car) {
		this.car = car;
	}

	@Override
	public String toString() {
		return "User [username=" + username + ", car=" + car + "]";
	}

}
