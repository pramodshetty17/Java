package singleton;

public class AdharCard {

	private static AdharCard ac;
	
	private AdharCard() {
		System.out.println("Create AdharCard ");
	}
	
	public static void createObject()
	{
		if(ac==null)
		{
			ac=new AdharCard();
			
		}
			
	}
}
