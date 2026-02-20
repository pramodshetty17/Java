package CCE;

import nonprimitive.son;

public class Solution {

	public static void main(String[] args) {
		
		Father f=new Daughter();
		
		if(f instanceof Son)
		{
			System.out.println("Down Casting to Son ");
			Son s=(Son) f;
			System.out.println(s.y+" "+s.z);
			
			
		}
		else if(f instanceof Daughter) {
			System.out.println("Down Casting to Daughter ");
			Daughter d=(Daughter) f;
			System.out.println(d.x+" "+d.z);
		}
		
	}
}
