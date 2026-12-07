import java.util.Scanner;
class FactorialNumber{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        int fact=1;
        while(num>0){
            int ld=num%10;
            for(int i=1;i<=ld;i++){
            fact=fact*i;
            System.out.println("Factorial of " +ld+ " is"+fact);
            num=num/10;
            }
        }
        System.out.println("Factorial of "+num+" is "+fact);
    }
}