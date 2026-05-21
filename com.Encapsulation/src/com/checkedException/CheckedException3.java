package com.checkedException;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
 

public class CheckedException3 {
	public static void main(String[] args) {
		File f = new File("hello.txt");
		Scanner sc = null;
		
		try {
			sc = new Scanner(f);
			while(sc.hasNextLine()) {
			System.out.println(sc.next());
		}
		}catch (FileNotFoundException e) {
			e.printStackTrace();
			System.out.println("=======================");
			System.out.println(e.getMessage());
			System.out.println("========================");
			System.out.println(e);
			
		} finally {
			sc.close();
		}
		System.out.println("=======================");
		System.out.println("successfull!!!");
			
	}

}

		
	

