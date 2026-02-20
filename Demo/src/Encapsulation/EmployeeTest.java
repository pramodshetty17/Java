package Encapsulation;

public class EmployeeTest {

	public static void main(String[] args) {
		
		Employee e=new Employee();
		e.setAge(-27);
		;
		e.setName("Pramod");
		System.out.println(e.getAge());
		System.out.println(e.getName());
	}
}
