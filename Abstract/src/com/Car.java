package com;

public abstract class Car extends Vehicle {

	abstract void stop();
	
	void shiftGear()
	{
		System.out.println("Car Gear Shifted");
	}
	
}
