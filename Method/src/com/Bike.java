package com;

public class Bike {
   void display(int x)
   {
	   System.out.println("X:"+x);
   }
   
   void display(int x, String y)
   {
	   this.display(10);
	   System.out.println("Age:"+x+" Name:"+y);
   }
   
   public static void main(String[] args) {
	
	   Bike b=new Bike();
	   
	   b.display(23, "Pramod");
}
}
