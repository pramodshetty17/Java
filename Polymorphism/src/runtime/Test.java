package runtime;

public class Test {

	public static void main(String[] args) {
		
		Vehicle v=new Car();
		v.start();
		Vehicle v2=new BIke();
		v2.start();
		
		System.out.println("----------------------");
		
		Vehicle vehicle;
		
		vehicle=new BIke();
		vehicle.start();
		vehicle=new Car();
		vehicle.start();
	}
}
