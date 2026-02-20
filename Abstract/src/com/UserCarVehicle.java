package com;

public class UserCarVehicle extends Car{

	void start()
	{
		System.out.println("Car Started");
	}
	
	void stop()
	{
		System.out.println("Car Stoped");
	}
	
	public static void main(String[] args) {
		
		UserCarVehicle u=new UserCarVehicle();
		
		u.start();
		u.shiftGear();
		u.stop();
		
	}
}
