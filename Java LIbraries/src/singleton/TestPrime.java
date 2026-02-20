package singleton;

public class TestPrime {

	public static void main(String[] args) {
		
	PrimeMinister pm =	PrimeMinister.createObject();
	System.out.println("Name:"+pm.name);
	}
}
