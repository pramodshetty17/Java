package nonprimitive;

public class TestFatherSon {

	public static void main(String[] args) {
		
		father f=new son();
		System.out.println("Age:"+f.age);
		
		
		son s=(son)f;
		System.out.println(s.age+" "+s.name);
	
		
		
		
	}
}
