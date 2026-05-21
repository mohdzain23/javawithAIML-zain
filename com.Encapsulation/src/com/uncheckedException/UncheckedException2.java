package com.uncheckedException;

public class UncheckedException2 {
	public static void main(String[] args) {
		System.out.println("Program starts");
		int str[]= {1,2,3,4,5,6};
		System.out.println("accessing 6th index");
		try {
			System.out.println("ele:"+str[6]);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("program closed");
	}

}
