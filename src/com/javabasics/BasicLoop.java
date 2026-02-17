package com.javabasics;

public class BasicLoop {

	public static void main(String[] args) {
		
		int a=1; //starting
		while(a < 4) {  //condition
			System.out.println(a);
			a++; //updation
		}
		
		int b=1;
		do{
			System.out.println("b:"+b);
			b++;
		}while(b<4);
		
		System.out.println("=================FOR LOOP");
		for(int i=1;i < 4;i++) {
			System.out.println("i:"+i);
		}
	}
}
