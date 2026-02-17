package com.loop.starpattern;

public class Triangle {

	public static void main(String[] args) {
		int star=0;
		star++;
		for(int i=1;i <= star;i++)
			System.out.print("*");
		
		System.out.println();
		
		star++;
		for(int i=1;i <= star;i++)
			System.out.print("*");
		
		System.out.println();
		
		star++;
		for(int i=1;i <= star;i++)
			System.out.print("*");
		
		System.out.println();
		
		star++;
		for(int i=1;i <= star;i++)
			System.out.print("*");
		
		System.out.println();
		
		System.out.println("====================================");
		
		
		
		int n=4,stars=0;
		for(int row = 1;row <= n;row++) {
		
			stars++;
			
			for(int i=1;i<=stars;i++)
				System.out.print("*");
			
			System.out.println();
		}
		
	}
}
