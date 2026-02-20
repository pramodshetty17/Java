package com;

public class Demo {

	public int hashCode()
	{
		return 234;
	}
	public static void main(String[] args) {
		
		Demo demo=new Demo();
		System.out.println(demo.hashCode());
	}
}
