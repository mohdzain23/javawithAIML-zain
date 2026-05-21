package com.checkedException;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class CheckedException {
	public static void main(String[] args)throws FileNotFoundException {
		PrintWriter pw = new PrintWriter("abc.txt");
		pw.write("Hellow world!!!.This is java programming.");
		pw.close();
		System.out.println("Successfull!!!");
	}
}
