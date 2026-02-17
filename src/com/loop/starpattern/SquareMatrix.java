package com.loop.starpattern;

public class SquareMatrix {

	public static void main(String[] args) {
		
		int n=10;
		for(int row=1;row <=n;row++) {
			for(int i=1;i<=n;i++)
				System.out.print("*");
			
			System.out.println("@");
		}
				
	}
}
