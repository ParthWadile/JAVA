public class Spy_number {
    public static void main(String[] args) {
        int num=123;
        int sum=0;
        int multi=1;

        while(num>0){
            int res=num%10;
            sum=sum+res;
            multi=multi*res;
            num=num/10;
        }
        System.out.println(sum);
        System.out.println(multi);
            if(sum==multi){
                System.out.println("Spy Number");
            }
            else{
                System.out.println("Not Spy Number");
            }
        }
    }

