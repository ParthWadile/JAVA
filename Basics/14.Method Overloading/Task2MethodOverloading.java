class Task2MethodOverloading{
	public static int calculate(int a, int b)
	{
	return a+b;
	}

	public static int calculate(int c , int d,int e)
	{
	return c - d-e;
	}

	public static double calculate(double j , double f)
	{
	return j*f;
	}

	public static int calculate(int g, int h,int z,int y)
	{
	return g/h/z/y;
	}

	public static void main(String [] args)
	{
	System.out.println(calculate(5,5));
	System.out.println(calculate(5,5,12));
	System.out.println(calculate(5.5,5.5));
	System.out.println(calculate(5,5,5,5));
	}
}