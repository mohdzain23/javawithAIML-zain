package com.arrayinjava;

import java.util.Arrays;

public class Array1 {
	public static void main(String[] args) {
		int arr[] = new int[5];
		arr[0]=120;
		arr[1]=130;
		arr[2]=140;
		System.out.println(arr[1]);
		System.out.println(Arrays.toString(arr));
		for (int ele : arr) {
			System.out.println(ele);
		}
	}

}
