package com;

public class Multiplication {

	int multi(int a,int b)
	{
		return a*b;
	}
	
	int multi(int a,int b,int c)
	{
		return a*b*c;
	}
	int multi(int a,int b,int c,int d)
	{
		return a*b*c*d;
	}
	
	public static void main(String[] args) {
		
		Multiplication m=new Multiplication();
		System.out.println(m.multi(10, 20));
		System.out.println(m.multi(21, 20, 10));
		System.out.println(m.multi(23, 12,10,25));
	}
}

