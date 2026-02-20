package DemoSwitch;

import java.util.Scanner;

public class Demo1 {
public static void main(String[] args) {
	
	Demo demo=new Demo();
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter Your Choice");
	int choice=scanner.nextInt();
	
	demo.check(choice);
}
}
