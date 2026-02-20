package com;

public class Largest {

	public static void main(String[] args) {
		
		int[] a= {10,30,44,99,100,123};
		
		int max=a[0];
		
		for (int i = 0; i < a.length; i++) {
			
			if(a[i]>max)
			{
				max=a[i];
			}
			
		}
		System.out.println("Maximum Number is:"+max);
		
		int min=a[0];
		
		for (int i = 0; i < a.length; i++) {
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		
		System.out.println("Minimum Number is:"+min);	
	}
	
	
	
	
	
	
	
	
	
	

}

  