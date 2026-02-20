package Array;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the size");
		int size=scanner.nextInt();
		
		int a[]=new int[size];
		
		System.out.println("Enter the "+size+" elements");
		for (int i = 0; i < a.length; i++) {
			a[i]=scanner.nextInt();
			
		}
		
		System.out.println("The reverse array are:");
		for (int i = a.length-1; i>=0; i--) {
			System.out.println(a[i]);
		}
		
		System.out.println("The Even Elements are");
		for (int i = 0; i < a.length; i++) {
			if(a[i]%2==0)
			{
				System.out.println(a[i]);
			}
		}
	}
}
