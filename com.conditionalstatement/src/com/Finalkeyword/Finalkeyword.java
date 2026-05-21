package com.Finalkeyword;

class Parent{
	public void display() {
		System.out.println("parent method");
	}
}

class child extends parent{
	
	@ override
	public void display() {
		System.out.println("Child method");
	}
}

public class Finalkeyword {
	public static void main(String[] args) {
		//1.variables
		final double pi=3.14;
		System.out.println("PI:"+pi);
		//pi=3.14
		final int marks;
		marks=245;
		marks=300;
		
	}

}
