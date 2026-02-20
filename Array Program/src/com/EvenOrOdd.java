package com;

import java.util.Iterator;

public class EvenOrOdd {

	public static void main(String[] args) {
		
		int[] a= {11,23,45,65,88,76,45,73};
		
	
		
		System.out.println("Even Numbers Are:");
		for (int i = 0; i < a.length; i++) {
			if(a[i]%2==0)
			{
				
				System.out.print(a[i]+" ");
			}
		}
		
		System.out.println();
		
		System.out.println("Odd Numbers Are:");
		for (int i = 0; i < a.length; i++) {
			if(a[i]%2!=0)
			{
				System.out.print(a[i]+" ");
			}
			
		}
		
		
	}
}
