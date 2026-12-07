
import java.util.Scanner;

public class xylemNumber {
    public static void main(String[] args) {
        Scanner  sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        int num=sc.nextInt();
        int inner_sum=0;
        int outer_sum=num%10;
        num=num/10;
        while(num>10){
            int id=num%10;
            inner_sum+=id;
            num=num/10;
        }
            outer_sum+=num;
        if(inner_sum==outer_sum){
            System.out.println("Xylem Number");
        }
        else{
            System.out.println("pholem Number");
        }
    }
}
