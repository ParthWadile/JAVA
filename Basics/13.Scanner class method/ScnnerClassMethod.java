//1.import the package
import java.util.Scanner;

class ScnnerClassMethod{
	public static void main(String [] args)
	{

	//2.create object 
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter NO :- ");

	//3.call using reference varaible

	int num = sc.nextInt();

	//print
	System.out.println(num);
	}
}