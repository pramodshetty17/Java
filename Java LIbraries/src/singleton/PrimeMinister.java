package singleton;

public class PrimeMinister {

	String name="Modi";
	
	
	private static PrimeMinister pm;
	
	private PrimeMinister()
	{
		System.out.println("Prime Minister Elected");
	}
	
	 public static PrimeMinister createObject() {
		
		 if(pm==null)
		 {
			 pm=new PrimeMinister();
		 }
		 return pm;
	}
}
