package com;

public class Student {

	int id;
	String name;
	
	 Student(int id,String name) {
		
		 this.id=id;
		 this.name=name;
	}
	
	public String toString()
	{
		return "Id:"+id+" Name:"+name;
		 
	}
	
	 
	 
	 public static void main(String[] args) {
		
		 Student s1=new Student(101, "Pramod");
		 Student s2=new Student(102, "Pratham");
		 
		 
		 System.out.println(s1);
		 System.out.println(s1);
		 
		 System.out.println("------------------------------------");
		 
		 System.out.println(s1.toString());
		 System.out.println(s1.toString());
	}
}
