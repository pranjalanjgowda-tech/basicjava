package com.classmethods;

public class GetFactorial {

	public static void main(String[] args) {
		
GetFactorial.call(5);
}

	private static void call(int num) {
		// TODO Auto-generated method stub
		//int num=5;
		int prod=1;
		for(int i=1;i<=num;i++) 
			prod=prod*i;
		System.out.println(prod);
		
	}
	
}

