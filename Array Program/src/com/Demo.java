package com;

import java.util.Iterator;

public class Demo {
    public static void main(String[] args) {
		
	
	int[] a;
	a=new int[3];
	
	System.out.println(a[0]);
	System.out.println(a[1]);
	System.out.println(a[2]);
	
	a[0]=10;
	a[1]=20;
	
	System.out.println(a[0]);
	System.out.println(a[1]);
	
	int[] x=new int[3];
	x[0]=30;
	x[1]=50;
	x[2]=100;
	
	System.out.println(x[0]);
	System.out.println(x[1]);
	System.out.println(x[2]);
	System.out.println("-------------------------");
	
	int[] y= {10,20,30};
	
	for(int i=0;i<y.length;i++)
	{
		System.out.println(y[i]);
	}
	System.out.println("-------------------------");
	for(int i=y.length-1;i>=0;i--)
	{
		System.out.println(y[i]);
	}
	
    }
}
