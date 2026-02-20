package com;

import java.util.Iterator;
import java.util.Scanner;

public class InputArray {
	
	public static void main(String[] args) {
		
		Scanner scanner= new Scanner(System.in);
		
		System.out.println("Enter the Size of the array");
		
		int size=scanner.nextInt();
		
		int[] a=new int[size];
		
		System.out.println("Enter the "+size+" elements in the array");
		
		for (int i = 0; i < a.length; i++) {
			a[i]=scanner.nextInt();
			
		}
		
		System.out.println("The array Elemnets Are");
		{
			for (int i = 0; i < a.length; i++) {
				System.out.println(a[i]);
			}
		}
	}

}
