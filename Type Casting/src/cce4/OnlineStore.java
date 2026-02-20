package cce4;

import java.awt.Choice;

public class OnlineStore {
	
	Store order(int choice)
	{
		if(choice==1)
		{
			Mobile m=new Mobile();
			return m;
		}
		else if (choice==2) {
			Laptop l=new Laptop();
			return l;
		}
		else if (choice==3) {
			ElectricGadgets e=new ElectricGadgets();
			return e;
		}
		else {
			return null;
		}
	}

}
