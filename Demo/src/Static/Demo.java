package Static;

public class Demo {

	static int age=10;
	static void display()
	{
		System.out.println("Hii Pramod Shetty");
	}
	static
	{
		System.out.println("Static Block");
	}
	
	public static void main(String[] args) {
		
		System.out.println(age);
		int a=Demo.age;
		System.out.println(a);
		Demo.display();
	}
}



