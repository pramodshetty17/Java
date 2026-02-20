package com;

import java.util.Iterator;

public class NumberOfOccurance {
	
	public static void main(String[] args) {
		
		int[] a= {10,20,30,40,20,50,10,20};
		
		int num=20;
		
		int count=0;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==num)
			count++;
		}
		System.out.println("The Number "+num+" is occur at "+count+" times");
	}

}
