import java.util.Scanner;
public class Sunny_no {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter The Number to check whether the number sunny number or not");
        int num= sc.nextInt();
        boolean isSunnyNumber=false;
        for (int i = 1; i < num; i++) {
            if (i * i == num+1) {
                isSunnyNumber=true;
                System.out.println(num+" number is sunny number");
                break;
            }
        }
        if(!isSunnyNumber){
            System.out.println(num+"Number is not Sunny Number");
        }
    }

    }
