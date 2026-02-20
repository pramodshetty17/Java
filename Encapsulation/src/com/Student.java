package com;

public class Student {
	
	private int id;
	private String name;
	private  double height;
	
    public void setId(int id) {
    	if(id>0)
		this.id = id;
	}
    
    public void setName(String name) {
		this.name = name;
	}
	
    public void setHeight(double height) {
		this.height = height;
	}
    
    public int getId() {
		return id;
	}
    
    public String getName() {
		return name;
	}
    
    public double getHeight() {
		return height;
	}

}
