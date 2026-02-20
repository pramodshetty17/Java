package Bank;


public class ATM implements Bank{

	int balance=5000;
	
	public void deposit(int amount)
	{
	   System.out.println("Deposit Rs."+amount);
	   balance=balance+amount;
	   System.out.println("Rs."+amount+" deposited sucessfull");
	}
	
	public void withdraw(int amount)
	{
		System.out.println("With draw Rs."+amount);
		   balance=balance-amount;
		   System.out.println("Rs."+amount+" With draw sucessfull");
	}
	
	public void checkBalance()
	{
		System.out.println("Available Balance is Rs."+balance);
	}
}
