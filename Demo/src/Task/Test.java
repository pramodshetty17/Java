package Task;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		
		Multi m=new MultiMethod();
		Scanner scanner=new Scanner(System.in);
		
		while(true)
		{
			System.out.println("1.Two Number\n2.Three Number\n3.Four Number\4.Exit");
			System.out.println("Enter Choice");
			int choice=scanner.nextInt();
			
		
			switch(choice)
			{
			 case 1:
				 System.out.println("Enter First Number");
				 int a=scanner.nextInt();
				 System.out.println("Enter Second Number");
				 int b=scanner.nextInt();
				 m.mul(a, b);
				 break;
				
			 case 2:
				 System.out.println("Enter First Number");
				 int c=scanner.nextInt();
				 System.out.println("Enter Second Number");
				 int d=scanner.nextInt();
				 System.out.println("Enter Third Number");
				 int e=scanner.nextInt();

				 m.mul(c, d,e);
				 break;
				 
			 case 3:
				 System.out.println("Enter First Number");
				 int f=scanner.nextInt();
				 System.out.println("Enter Second Number");
				 int g=scanner.nextInt();
				 System.out.println("Enter Third Number");
				 int h=scanner.nextInt();
				 System.out.println("Enter Fourth Number");
				 int i=scanner.nextInt();
				 m.mul(f,g,h,i);
				 break;
				 
			case 4:
				System.out.println("Thank you");
				System.exit(0);
				break;
				
			default:
				System.out.println("Invalid Choice");
				 
				 
			}
			}
		}
	}

