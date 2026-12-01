class EvenOdd{
	public static void main(String[] args)
	{
	  int num=-10;

	  String res=(num%2==0)? (num >0 ?"Positive Even ":"Negative Even")
	  :"Not An Even Number";
	  System.out.println(res);

	  // String res=(num%2==0 && num>0)?"Positive Even":"Negative Odd";
	  //   System.out.println(res);
	}
}
