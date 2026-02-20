package Calculator;

public class Calci implements Calculator {

    public void sum(int a,int b)
	{
		int sum=a+b;
		System.out.println("Sum of two Number Is:"+sum);
	}
    
    public void sub(int a,int b)
	{
		int sub=a-b;
		System.out.println("Suntraction of two Number Is:"+sub);
	}
    
    public void mul(int a,int b)
	{
		int mul=a*b;
		System.out.println("Multiplication of two Number Is:"+mul);
	}
    
    public void div(int a,int b)
	{
		int div=a/b;
		System.out.println("Division of two Number Is:"+div);
	}
}
