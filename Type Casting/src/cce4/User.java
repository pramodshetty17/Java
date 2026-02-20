package cce4;

import java.util.Scanner;

public class User {

	public static void main(String[] args) {
		
		OnlineStore o=new OnlineStore();
		Scanner scanner=new Scanner(System.in);
		
		for (int i = 0; i <=5; i++) {
			System.out.println("Enter Your Choice:");
			System.out.println("1.Mobile\n2.Laptop\n3.Electric Gadgets");
			int choice=scanner.nextInt();
			
			Store obj=o.order(choice);
			
			if (obj instanceof Mobile) {
				System.out.println("Mobile Ordered Successfully");
				System.out.println("It Will Deleivey Soon ");
			}
			else if (obj instanceof Laptop) {
				System.out.println("Laptop Ordered Successfully");
				System.out.println("It Will Deleivey Soon ");
			}
			else if(obj instanceof ElectricGadgets){
				System.out.println("Electric Gadgets Ordered Successfully");
				System.out.println("It Will Deleivey Soon ");
			}
			else {
				System.out.println("Invalid choice");
				System.out.println("Order Unsucessfull ");
			}
		}
	}
}
