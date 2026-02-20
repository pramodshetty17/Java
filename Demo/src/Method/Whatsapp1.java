package Method;

public class Whatsapp1 extends Whatsapp2 {

	void message()
	{
		super.message();
		System.out.println("Blue Tick");
	}
	void call()
	{
		super.call();
		System.out.println("Video Call");
	}
	
	void status()
	{
		System.out.println("Image Only");
	}
}
