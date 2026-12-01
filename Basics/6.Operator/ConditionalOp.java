class ConditionalOp{
	public static void main(String[] args)
	{
	  /*SYNTAX:-
	  op1(condition)?op2(value/var/expression) [true]:op3(value/var/expression)[false]
	  */

		int a=10;
		int b=23;

		String c =(a<b)?"Smaller number":"Greater number";
		System.out.println(c);

		String d=(a % 2==0)?"Even Number":"Odd number";
		System.out.println(d);

		String e=(b % 2==0)?"Even Number":"Odd number";
		System.out.println(e);
	}
}