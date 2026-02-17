package com.javabasics;

public class ElseifLadder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int marks=96;
 
 if (marks >=35 && marks <=75) {
	 System.out.println("PASS");
	 
 }
 else if (marks<35) {
	 System.out.println("FAIL");
 }
 else if(marks>=75&&marks<=100) {
	 System.out.println("DISTINCTION");
 }
 else {
	 System.out.println("invalid input");
 }
	}

}
