package com.classmethods;

public class Communication {

	
	public static void main(String[] args) {
		Communication.call("anushka","pranjala");
		Communication.call("rashmika","rakshitha");
	}
	private static void call(String heroine,String hero) {
		System.out.println("heroine " +heroine+ " is continuosly talking on mobile with " +hero);
	}
}
