

/*
** This is a concrete class, it is a Vehicle and it is Refuelable
*/

package com.ph.M2_ACTIVITY6;

public class Truck extends Vehicle implements Refuelable{

	Boolean isRunning = false;
	Boolean isRefueled = false;
	
	public Truck (String brand, Integer numberOfWheels) {
		this.setBrand(brand);
		this.setWheels(numberOfWheels);
		System.out.println(this.brand + " created with " + this.numberOfWheels + " wheels");

	
	}
	
		public void startEngine() {
			System.out.println(this.brand + " is running");
			this.isRunning = true;
	} 
	


}
