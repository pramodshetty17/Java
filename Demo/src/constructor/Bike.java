package constructor;

public class Bike extends Car {

	 Bike() {
		 this(1450000);
		System.out.println("Hii Pramod");
	}
	 
	 Bike(int cost)
	 {
		 this("X pulse");
		 System.out.println(cost);
	 }
	 
	 Bike(String name)
	 {
		 super();
		 System.out.println(name);
	 }
}
