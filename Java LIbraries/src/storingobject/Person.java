package storingobject;

public class Person {

	int id;
	String name;
	
	 Person(int id,String name) {
		this.id=id;
		this.name=name;
	}
	 
	 public String toString() {
		 return "Id:"+id+" Name:"+name;
	 }
	 
	 
	 public static void main(String[] args) {
		
		Person p1=new Person(101, "Pramod");
		Person p2=new Person(102, "Prasad");
		Person p3=new Person(103, "Pratham");
		
		Person[] p=new Person[3];
		
		p[0]=p1;
		p[1]=p2;
		p[2]=p3;
		
		for (int i = 0; i < p.length; i++) {
			System.out.println(p[i]);
		}
	}
}
