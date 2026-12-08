
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=153;
        int temp=num;
        int count=0;
        int sum=0;
        while(num>0){
            count++;
            num=num/10;
        }
        num=temp;
        while(num>0){
            int ld=num%10;
            int product=1;
        for(int i=1;i<=count;i++){
            product =product*ld;
        }
        sum=sum+product;
        num=num/10;
    }
    if(temp==sum){
        System.out.print(+temp+" is Armstrong Number");
    }
    else{
        System.out.println(+temp+" is Not Armstrong Number");
    }
    }
}
