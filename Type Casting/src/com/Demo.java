package com;

public class Demo {

	public static void main(String[] args) {

		System.out.println("-------------Widening-------------- ");
		
		int a=10;
		double b=a;
		
		System.out.println(a+" "+b);
		
		char c='A';
		int d=c;
		
		System.out.println(c+" "+d);
		
		int i=26;
		float j=i;
		
		System.out.println(i+" "+j);
		
		System.out.println("-------------Narrowing-------------- ");
		
		double e=5.45;
		int f=(int)e;
		
		System.out.println(e+" "+f);
		
		int g=89;
		char h=(char)g;
		
		System.out.println(g+" "+h);
		
		
	}
}
