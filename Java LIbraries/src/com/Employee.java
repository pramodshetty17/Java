package com;

public class Employee {

	String name;
	
	Employee(String name)
	{
		this.name=name;
	}
	
	public String toString() {
		return name;
	}
	public static void main(String[] args) {
		
		Employee e1=new Employee("Pramod");
		Employee e2=new Employee("Prasad");
		
		System.out.println(e1);
		System.out.println(e2);
	}
}
