package singleton;

public class PFAccount {

	int UAN=20260189;
	
	private static PFAccount pf;
	
	private PFAccount()
	{
		System.out.println("PF Account Created Sucessfull");
	}
	
	public static PFAccount createObj()
	{
		if(pf==null)
		{
			pf=new PFAccount();
		}
		return pf;
	}
}
