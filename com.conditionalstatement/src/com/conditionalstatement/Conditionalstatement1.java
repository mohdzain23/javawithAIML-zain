package com.conditionalstatement;

import java.util.Scanner;

public class Conditionalstatement1 {
	public static void main(String[] args) {
		/*
		 * if,if else if,switch
		 * Green--->Go
		 * red--->Stop
		 * yelloW--->ready
		 * ------ inValid
		 */
		//String str1="green";
		//String str2="green";
		//String str2=new String("green");
		//System.out.println("1:"+(str1==str2));//false
		//System.out.println("2:"+str1.equals(str2));//true
		//System.out.println("2:"+str2.compareTo(str2));//0
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value:");
		String userInput=sc.next();     
		
		if(userInput.equalsIgnoreCase("green")) {
			System.out.println("Go");
		}
		else if(userInput.equalsIgnoreCase("red")) {
			System.out.println("Stop");
		}
		else if(userInput.equalsIgnoreCase("Yellow")) {
			System.out.println("Ready");
		}else {
			System.out.println("Invalid");
		}
				
		}
	}
