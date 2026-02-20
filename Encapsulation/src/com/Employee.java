package com;

public class Employee {

	private int id;
	private String name;
	
	public void setId(int id) {
		if(id>0)
		{
			System.out.println("Id is valid");
		     this.id = id;
		}
		else {
			{
				System.out.println("Id is not Valid");
			}
		}
	}
	
	public int getId() {
		return id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
}
