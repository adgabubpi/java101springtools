package com.ph.M2_ACTIVITY6;


public class Exercise2 {

	public static void main(String[] args) {
      // instantiate Car and Truck
      // call their methods
		
		
		Vehicle toyota = new Car("Toyota", 4);
		Vehicle hino = new Truck("Hino", 10);
		
        toyota.refuel();
		toyota.startEngine();
		toyota.destroy();
		
        hino.refuel();
		hino.startEngine();
		hino.destroy();
		
	}

}
