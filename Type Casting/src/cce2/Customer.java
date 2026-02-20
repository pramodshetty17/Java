package cce2;

import java.util.Scanner;

public class Customer {

	public static void main(String[] args) {
		
		Hotel h=new Hotel();
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter A choice");
		int a=scanner.nextInt();
		
		Food obj=h.orderFood(a);
		
		if (obj instanceof Idly) {
			System.out.println("Order Idly");
		}
		else if (obj instanceof Vada) {
			
			System.out.println("Order Vada");
			
		}
		else {
			System.out.println("Order Dosa");
		}
	}
}
