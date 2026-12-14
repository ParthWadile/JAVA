class TaskMethodOverloading{
	public static int getcube(int r)
	{
	return r*r*r;
	}
	public static double getcube(double a)
	{
		return a*a*a;
	}
	public static void main(String [] args)
	{
	System.out.println(getcube(5));
	System.out.println(getcube(5.5));
	}
}


