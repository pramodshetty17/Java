package String;

public class Demo {

	public Demo(String name) {
		
	}
	public static void main(String[] args) {
		
		String s=new String("Pramod");
		String s1=new String("A");
		String s3=new String("Pramod");
		String s4=new String("Pramod");
		
		Demo d1=new Demo("Pramod");
		Demo d2=new Demo("B");
		Demo d3=new Demo("Pramod");
		
		
		System.out.println(d1);
		System.out.println(d2.hashCode());
		System.out.println(d1.equals(d3));
		
		System.out.println("-------------------------------");
		
		System.out.println(s);
		System.out.println(s1.hashCode());
		System.out.println(s3.equals(s4));
		
		
		
	}
}
