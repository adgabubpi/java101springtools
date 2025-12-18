/**
** This an abstract class with attributes
** - numberOfWheels
** - brand
** and methods
** - a concrete method destroy()
** - an abstract method startEngine()

*/
package com.ph.M2_ACTIVITY6;

public abstract class Vehicle {
	
	String brand;
	Integer numberOfWheels;
	
	public abstract void startEngine();
	
	public void refuel() {
		System.out.println(this.brand + " is fueled");
	}
	
	public void destroy() {
		System.out.println(this.brand + " destroyed");
	}
	
	public void setBrand (String brand) {
		this.brand = brand;
	}
	
	public void setWheels (Integer numberOfWheels) {
		this.numberOfWheels = numberOfWheels;
	}
	
	public String getBrand () {
		return brand;
	}
	
	public Integer getWheels () {
		return numberOfWheels;
	}
	
}
