package com.ph.M2_ACTIVITY5;


public abstract class Executable {
   // seatwork: add your methods here
	
	String name;
	Boolean IsRunning = false;

			
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	
	public void run() {
		this.IsRunning = true;
	}
	

	public void stop() {
		this.IsRunning = false;
		
	}
	
	public Boolean check() {
		return IsRunning;
	}
	
	
}
