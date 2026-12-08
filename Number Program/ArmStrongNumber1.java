public class ArmStrongNumber1{
    public static int getCount(int num){
        int count=0;
        while(num>0){
            count++;
            
            num=num/10;
        }
        return count;
    }
    public static int getSum(int  num, int count){
        int sum=0;
        while(num>0){
            int product=1;
            int ld=num%10;
            for(int i=1;i<=count;i++){
                product=product*ld;
            }
            sum=sum+product;
            num=num/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int num=153;
        if(num== getSum(num,getCount(num))){
            System.out.println(num+" ArmStrong Number");
        }
        else{
            System.out.println(num+" is not ArmStrong Number");
        }
    }

}