package nonprimitive;



public class TestVehicleCar {

	public static void main(String[] args) {
		
		Vehicle v=new Car();
		System.out.println("Name:"+v.name);
		v.start();
		
		
		Car c= (Car)v;
		
		System.out.println("Name:"+c.name+" Brand:"+c.brand);
		
		c.start();
		c.stop();
		
		
	}
}
