package com;

public class StudentTest {
	
	public static void main(String[] args) {
		
		Student s=new Student();
		
		s.setId(23);
		s.setName("Pramod");
		s.setHeight(5.3);
		
		int id=s.getId();
	    String name=s.getName();
		double height= s.getHeight();
		
		System.out.println(id);
		System.out.println(name);
		System.out.println(height);
		            
		
		
	}

}
