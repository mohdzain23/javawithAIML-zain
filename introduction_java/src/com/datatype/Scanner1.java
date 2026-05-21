package com.datatype;

import java.util.Scanner;

public class Scanner1 {
	public static void main(String[]args) {
		// to use scanner we need to create object of a scanner class
		// classname objectname=new classname();
		/*
		 * djvq
		 */
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int marks=sc.nextInt();
		System.out.println("your marks is:"+marks);
	}

}
