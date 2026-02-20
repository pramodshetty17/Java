package singleton;

public class Account {

	private static Account obj=null;
	
	private Account()
	{
		System.out.println("Object Created");
	}
	
	public static void createObject()
	{
		if(obj==null)
		{
			obj=new Account();
		}
		else {
			System.out.println("Cannot create object");
		}
	}
}
