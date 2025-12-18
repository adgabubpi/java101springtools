package com.ph.M2_ACTIVITY5;

public class M2_ACTIVITY5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Executable excel = new MSExcel("MS Excel");
		Executable word = new MSWord("MS Word");
		
		runProgram(excel);
		runProgram(word);
		
		checkProgram(excel);
		checkProgram(word);
		
		stopProgram(excel);
		stopProgram(word);
		
		checkProgram(excel);
		checkProgram(word);

	}
	
	private static void runProgram(Executable executableProgram) {
		executableProgram.run();
	}
	
	private static void stopProgram(Executable executableProgram) {
		executableProgram.stop();
	}

	private static void checkProgram(Executable executableProgram) {
		Boolean statusProgram = executableProgram.check();
		
		if (statusProgram == true) {
			System.out.println(executableProgram.getName() + " is running");
			}
		else {
			System.out.println(executableProgram.getName() +" has stopped");
			}
	}

}
