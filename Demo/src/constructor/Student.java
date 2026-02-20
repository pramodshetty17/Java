package constructor;

public class Student {

	String name;
	int id;
	
	public static void main(String[] args) {
		
		Student s1=new Student();
		Student s2=new Student();
		
		s1.name="Pramod";
		System.out.println(s1.name);
	}
}
