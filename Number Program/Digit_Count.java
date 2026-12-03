class Digit_Count{
    public static void main(String[] args) {
        int num=123;
        int count=0;

        while(num>0){
            count++;
            num=num/10;
        }
        System.out.println("The Count of the Number is :" + count);
    }
}