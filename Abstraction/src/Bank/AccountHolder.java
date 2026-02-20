package Bank;

import java.util.Scanner;

public class AccountHolder {

	public static void main(String[] args) {
		
		Bank b=new ATM();
		
		while(true)
		{
			System.out.println("WelCome To SBI ATM");
			System.out.println("-----------------------------------");
			
			Scanner s=new Scanner(System.in);
			System.out.println("1.Deposit\n2.WithDraw\n3.Check Balance\n4.Exit");
			System.out.println("Enter Choice");
			int choice=s.nextInt();
			
			switch(choice)
			{
			case 1:
				System.out.println("Enter Amount to be deposit");
				int dAmt=s.nextInt();
				b.deposit(dAmt);
				break;
			case 2:
				System.out.println("Enter Amount to be Withdraw");
				int WAmt=s.nextInt();
				b.withdraw(WAmt);
				break;
			case 3:
				b.checkBalance();
				break;
			case 4:
				System.out.println("Thank You For Choosing SBI");
				System.exit(0);
				break;
				
			default:
				System.out.println("Invaid Choice");
			}
			
			System.out.println("--------------------------------");
		}
		
	}
}
