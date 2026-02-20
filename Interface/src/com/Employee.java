package com;

public class Employee extends Sds implements QSpider,JSpider{
	
	public void test()
	{
		System.out.println("Testing App");
	}
	
	public void develop()
	{
		System.out.println("Developing app");
	}
	
	public static void main(String[] args) {
		
		Employee e=new Employee();
		
		e.develop();
		e.test();
		e.work();
	}

}
