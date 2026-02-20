package Array;

import java.util.Iterator;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter the Size Of the Array");
		int size=scanner.nextInt();
		
		int[] a=new int[size];
		
		System.out.println("Enter the "+size+" elements ");
		for (int i = 0; i < a.length; i++) {
			a[i]=scanner.nextInt();
		}
		System.out.println("The Array elements are:");
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		
		System.out.println("Enter the number to find");
		int element=scanner.nextInt()
;		int count=0;
		for (int i = 0; i < a.length; i++) {
			
			if(a[i]==element)
				count++;
		}
		System.out.println("The Element "+element+" is occur at "+count+" times");
	}
}
