package com;

public class BankUser implements SBIBank{

	public void deposit()
	{
		System.out.println("Deposit Money");
	}
	
	public void withDraw() {
		System.out.println("With Draw Money");
	}
	
	public static void main(String[] args) {
		
		BankUser b=new BankUser();
		b.deposit();
		b.withDraw();
	}
}
