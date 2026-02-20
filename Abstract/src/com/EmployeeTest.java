package com;

public class EmployeeTest extends Employee {

	void work()
	{
		System.out.println("Working");
	}
	public static void main(String[] args) {
		
		EmployeeTest e=new EmployeeTest();
		e.work();
	}
}
