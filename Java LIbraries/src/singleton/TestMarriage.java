package singleton;

public class TestMarriage {

	public static void main(String[] args) {
		
		Marriage obj=Marriage.createObj();
		
		System.out.println("At the age of:"+obj.age);
	}
}
