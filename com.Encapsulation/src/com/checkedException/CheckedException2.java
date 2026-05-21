package com.checkedException;

import java.io.PrintWriter;

public class CheckedException2 {
	public static void main(String[] args) {
		PrintWriter pw = null;
		
		try {
			pw = new PrintWriter("hello.txt");
			pw.write("hello world !!!. this is java programming,");
			System.out.println("done");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("=======================");
			System.out.println(e.getMessage());
			System.out.println("========================");
			System.out.println(e);
			
		} finally {
			pw.close();
			System.out.println("file is closed");
		}
		System.out.println("successfull!!!");
			
	}

}

		
	

