package singleton;

public class TestPFAccount {

	public static void main(String[] args) {
		
		PFAccount obj=PFAccount.createObj();
		
		System.out.println("UAN Number:"+obj.UAN);
	}
}
