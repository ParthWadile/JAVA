public class Product_of_all_digits {
    public static void main(String[] args) {
        int num=123;
        int multi=1;

        while(num>0){
            int res=num%10;
            multi=multi*res;
            num=num/10;
        }
        System.out.println(multi);
    }
}
