package Calculator;

import java.util.Scanner;

public class User1 {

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
			if(choice>=1 && choice<=4)
			{
				System.out.println("Enter the Value Of First Number");
				int a=s.nextInt();
				System.out.println("Enter the Value Of Second Number");
				int b=s.nextInt();
			
			switch(choice)
			{
			case 1:
				
				cal.sum(a, b);
				break;
			case 2:
				
				cal.sub(a, b);
				break;
			case 3:
				
				cal.mul(a, b);
				break;
			case 4:
				
				cal.div(a, b);
				break;
			
			}
			
			}
			else if(choice==5){
				System.out.println("Thank You");
				System.exit(0);
			}
			else {
				System.out.println("Invalid Choice");
			}
			}
		}
	}









