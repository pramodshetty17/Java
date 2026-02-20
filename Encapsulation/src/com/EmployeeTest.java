package com;

public class EmployeeTest {
	
	public static void main(String[] args) {
		
		Employee e=new Employee();
		
	e.setId(0);
	int age=e.getId();
	e.setName("Pramod");
	String name=e.getName();
	
	System.out.println("Name:"+name+" --- Age:"+age);
	}
}
