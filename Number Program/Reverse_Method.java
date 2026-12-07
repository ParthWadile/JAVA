public class Reverse_Method {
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
        int num=123;
        System.out.println(getRev(num));
        // if(num==getRev(num)){
        //     System.out.println("Reverse Number");
        // }
        // else{
        //     System.out.println("Not Reverse Number");
        // }
    }
}
