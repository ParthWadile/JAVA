class Neon_number{
    public static void main(String[] args) {
        int num=9;
        int sq=num*num;
        int sum=0;
        while(sq>0){
            int ld =sq%10;
            sum=sum+ld;
            sq=sq/10;
        }
        if(sum==num){
            System.out.println("Neon Number");
        }
        else{
            System.out.println("Not Neon Number");
        }
    }
}