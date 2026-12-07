public class Palindrome {
    public static void main(String[] args) {
        int num=121;
        int res=0;

        while(num>0){
            int LD=num%10;
            res=res*10+LD;
            num=num/10;
        }
        if(num == res){
            System.out.println("Palindrome number");
        }
        else{
            System.out.println("Not Palindrome number");
        }
    }
}
