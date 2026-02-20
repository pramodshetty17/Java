package cce1;

public class Solution {

	public static void main(String[] args) {
		
		Vehicle vehicle=new Bike();
		
		if(vehicle instanceof Bike)
		{
			Bike bike=(Bike) vehicle;
			System.out.println(bike.brand+" "+bike.cost);
		}
		else if (vehicle instanceof Car) {
			
			Car car=(Car) vehicle;
			System.out.println(car.brand+" "+car.fuel);
			
		}

	}

}
