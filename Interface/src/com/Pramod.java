package com;

public class Pramod implements Person {
	
	public void  study()
	{
		System.out.println("Study Well");
	}
	
	public static void main(String[] args) {
		
		System.out.println(Person.name);
		
		Pramod pramod=new Pramod();
		pramod.study();
	}
}