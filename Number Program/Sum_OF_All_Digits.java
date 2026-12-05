public class Sum_OF_All_Digits {
    public static void main(String[] args) {
        int num=123;
        int sum=0;

        while(num>0){
            int res=num%10;
            sum=res+sum;
            num=num/10;
        }
        System.out.println(sum);
    }
}
