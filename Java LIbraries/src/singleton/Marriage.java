package singleton;

public class Marriage {

	int age=23;
	
	private static Marriage m;
	
	private Marriage()
	{
		System.out.println("Got Married");
	}
	
	public static Marriage createObj()
	{
		if(m==null)
		{
			m=new Marriage();
		}
		return m;
	}
}
