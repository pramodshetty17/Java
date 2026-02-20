package Calculator;

import java.util.Scanner;

public class User {

	public static void main(String[] args) {
		
		Calculator cal=new Calci();
		
		System.out.println("Welcome To Calculator");
		System.out.println("-----------------------------------");
		Scanner s=new Scanner(System.in);
		
		while(true)
		{
			System.out.println("1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Exit");
			System.out.println("Enter your choice");
			int choice=s.nextInt();
			
			switch(choice)
			{
			case 1:
				System.out.println("Enter the Value Of First NUmber");
				int a=s.nextInt();
				System.out.println("Enter the Value Of Second NUmber");
				int b=s.nextInt();
				cal.sum(a, b);
				break;
			case 2:
				System.out.println("Enter the Value Of First NUmber");
				int c=s.nextInt();
				System.out.println("Enter the Value Of Second NUmber");
				int d=s.nextInt();
				cal.sub(c, d);
				break;
			case 3:
				System.out.println("Enter the Value Of First NUmber");
				int e=s.nextInt();
				System.out.println("Enter the Value Of Second NUmber");
				int f=s.nextInt();
				cal.mul(e, f);
				break;
			case 4:
				System.out.println("Enter the Value Of First NUmber");
				int h=s.nextInt();
				System.out.println("Enter the Value Of Second NUmber");
				int i=s.nextInt();
				cal.div(h, i);
				break;
			case 5:
				System.out.println("Thank you");
				System.exit(0);
			default:
				System.out.println("Invalid Choice");
			}
		}
	}
}
