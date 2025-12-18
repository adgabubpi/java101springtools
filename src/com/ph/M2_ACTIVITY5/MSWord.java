package com.ph.M2_ACTIVITY5;


public class MSWord extends Executable {
	
	public MSWord (String name) {
		this.setName(name);
	}
	
	@Override
	public void run() {
		String message = "Opening MS Word...";
		System.out.println(message);
		this.IsRunning = true;

	}
	
	@Override
	public void stop() {
		String message = "Stopping MS Word...";
		System.out.println(message);
		this.IsRunning = false;
	}
	
}

