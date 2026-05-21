package com.conditionalstatement;

import java.util.Scanner;

public class Forloop {
	public static void main(String[] args) {
		int num = 10;
		
		for(int i=1; i<=num;i++) {
			if(1==5) {
				continue;
			}else if(i==9){
				break;
			}
		System.out.println(i+"");
		}
		

}
}