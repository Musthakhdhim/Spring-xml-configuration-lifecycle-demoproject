package com.hcl.comp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class VehicleService {
	
	@Autowired
	private Vehicle vehicle1;
	
	@Autowired
	@Qualifier("car")
	private Vehicle vehicle2;
	
	@Autowired
	@Qualifier("bus")
	private Vehicle vehicle3;

	public VehicleService(Vehicle vehicle1, Vehicle vehicle2, Vehicle vehicle3) {
		super();
		this.vehicle1 = vehicle1;
		this.vehicle2 = vehicle2;
		this.vehicle3 = vehicle3;
	}

	public VehicleService() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Vehicle getVehicle1() {
		return vehicle1;
	}

	public void setVehicle1(Vehicle vehicle1) {
		this.vehicle1 = vehicle1;
	}

	public Vehicle getVehicle2() {
		return vehicle2;
	}

	public void setVehicle2(Vehicle vehicle2) {
		this.vehicle2 = vehicle2;
	}

	public Vehicle getVehicle3() {
		return vehicle3;
	}

	public void setVehicle3(Vehicle vehicle3) {
		this.vehicle3 = vehicle3;
	}
	
	public void startJourney() {
		vehicle1.drive();
		vehicle2.drive();
		vehicle3.drive();
	}
}
