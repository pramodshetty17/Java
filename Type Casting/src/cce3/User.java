package cce3;

import java.util.Scanner;

public class User {
	
	public static void main(String[] args) {
		
		Cafe c=new Cafe();
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter Choice:");
		System.out.println("1.Coffe\n2.Tea");
		int choice=scanner.nextInt();
		
		Bevarage obj=c.orderBevarage(choice);
		
		if(obj instanceof Coffee)
		{
			System.out.println("Orderde Coffe");
		}
		else if (obj instanceof Tea) {
			System.out.println("Ordered Tea");
			
		}
		else {
			System.out.println("Invalid Choice");
		}
	}

}
