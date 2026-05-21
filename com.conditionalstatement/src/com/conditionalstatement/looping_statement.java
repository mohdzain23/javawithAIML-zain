package com.conditionalstatement;

import java.util.Scanner;

public class looping_statement {
	public static void main(String[] args) {
		//using while loop print number from 1 to user entered value
		
		Scanner sc= new Scanner(System.in);
		int value=0;
		do {
			System.out.println("Enter a number:");
			value = sc.nextInt();
		}while(value<=0);
		
		System.out.println("Your entered value:"+value);3
		
		
	}

}
