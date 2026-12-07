public class Palindrome_method {
    public static int getRev(int num){
        int res=0;

        while(num>0){
            int LD=num%10;
            res=res*10+LD;
            num=num/10;
        }
        return res;
    }
    public static void main(String[] args) {
        int num=121;
        if(num==getRev(num)){
            System.out.println("Palindrome");
        }else{
            System.out.println(" Not Palindrome");
        }
    }
}
