class RelationalOp{
	public static void main(String[] args)
	{
	/*
	1.==
	2.!=
	3.>
	4.<
	5.>=
	6.<=*/
	int a=10;
	int b=30;

	boolean c = a==b;
	System.out.println("The output of == is: " + c );

	boolean d= a!=b;
	System.out.println("The output of != is: " + d);

	boolean e= a>b;
	System.out.println("The output of > is: " + e);

	boolean f=a<b;
	System.out.println("The output of < is: " + f);

	boolean g=a>=b;
	System.out.println("The output of >= is: " + g);

	boolean h=a<=b;
	System.out.println("The output of <= is: " + h);
	}
}