package com;

import java.util.Scanner;

public class input2 {

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the Size of the Array");
		int size=scanner.nextInt();
		
		int[] a=new int[size];
		
		System.out.println("Enter "+size+" elements ");
		for (int i = 0; i < a.length; i++) {
			a[i]=scanner.nextInt();
		}
		
		System.out.println("The array Elements are:");
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		System.out.println("Find the number Of occurance of Elements");
		int elements=scanner.nextInt();
		int count=0;
		
		for (int i = 0; i < a.length; i++) {
			if(elements==a[i])
				count++;
		}
		
		System.out.println("The Number occurence of "+elements+" is "+count);
		
	}
}
