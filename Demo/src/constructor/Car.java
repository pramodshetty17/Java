package constructor;

public class Car {

	 Car() {
		 this("Mahindra");
		System.out.println("Hello Pramod");
	}
	 
	 Car(int cost)
	 {
		 System.out.println("Cost Of Car is:"+cost);
	 }
	 Car(String brand)
	 {
		 this("Thar",2025);
		 System.out.println("Brand Of the Car"+brand);
	 }
	 Car(String name,int model)
	 {
		 this(2030000);
		 System.out.println("Name of the Car"+name+" Model of the Car"+model);
	 }
}
