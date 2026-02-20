package com;

public class Student {

	int id;
	String name;
	double height;
	char section;
	
	public Student(int id,String name,double height,char section) {
		this.id=id;
		this.name=name;
		this.height=height;
		this.section=section;
	}
	void display()
	{
		
		System.out.println("Id:"+id+"\nName:"+name+"\nHeight:"+height+"\nSection:"+section);
		System.out.println("---------------------------------------");
	}
	void names(String name)
	{
		System.out.println("Id:"+id+"\nName:"+name+"\nHeight:"+height+"\nSection:"+section);
		System.out.println("---------------------------------------");
	}
	
	public static void main(String[] args) {
		
		Student s1=new Student(101, "Pramod", 5.2, 'A');
		Student s2=new Student(102, "Prasad", 5.9, 'B');
		Student s3=new Student(103, "Pratham", 5.1, 'C');
		Student s4=new Student(104, "Nithi", 5.6, 'D');
		
		Student[] s= {s1,s2,s3,s4};
		
		for (int i = 0; i < s.length; i++) {
		s[i].display();
		}
		
	}
	
}
