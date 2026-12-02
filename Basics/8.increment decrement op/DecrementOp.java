class DecrementOp{
	public static void main(String[] args)
	{
		int a=10;
		int b=(a++)+(a--)+(++a)+(--a);
		int c=(b++)+(--a)-b+(--b);
		int d=a+ b+(c++)+(--c);

		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
}