package constructor;

public class ConChain {

	 ConChain() {
		 this(10);
		System.out.println("Hii Pramod");
		
	}
	 
	 ConChain(int age)
	 {
		 System.out.println("Age:"+age);
	 }
	 
	 ConChain(String name,int id)
	 {
		 
		 System.out.println("Name:"+name+" Id:"+id);
		 this();
	 }
}
