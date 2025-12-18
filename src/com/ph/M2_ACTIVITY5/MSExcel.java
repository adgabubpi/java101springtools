package com.ph.M2_ACTIVITY5;


public class MSExcel extends Executable {
	
	public MSExcel (String name) {
		this.setName(name);
	}
	
	
	@Override
	public void run() {
		String message = "Opening MS Excel...";
		System.out.println(message);
		this.IsRunning = true;

	}
	
	@Override
	public void stop() {
		String message = "Stopping MS Excel...";
		System.out.println(message);
		this.IsRunning = false;
	}
	
}
