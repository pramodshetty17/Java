package Bank;

public class User {

	public static void main(String[] args) {
		
		Bank b=new ATM();
		
		b.deposit(19100);
		b.checkBalance();
		System.out.println("------------------------------------------------");
		b.withdraw(8500);
		b.checkBalance();
		System.out.println("------------------------------------------------");
		b.checkBalance();
		System.out.println("------------------------------------------------");
		b.withdraw(1000);
		b.checkBalance();
		System.out.println("------------------------------------------------");
		b.withdraw(1000);
		b.checkBalance();
		System.out.println("------------------------------------------------");
		
		
	}
}
