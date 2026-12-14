import java.util.Scanner;

class DynamicReadEx2{
	public static int getCube(int a)
	 {
	return a*a*a;
	 }
	public static void main(String [] args)
	{
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter NO:-");

	int num= sc.nextInt();

	int cube = getCube(num);

	System.out.println(cube);
	}
}