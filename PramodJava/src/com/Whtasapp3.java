package com;

public class Whtasapp3 extends Whatsapp2 {

	void message()
	{
		super.message();
		System.out.println("blue Tick");
	}
	void call()
	{
		super.call();
		System.out.println("Video call");
	}
	void status()
	{
		System.out.println("Image");
	}
}
