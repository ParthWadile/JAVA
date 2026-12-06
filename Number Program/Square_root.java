public class Square_root {
    public static void main(String[] args) {
        int num=16;

        for(int i=1;i<num;i++){
            if(i*i==num){
                System.out.println("Square Root : " + i);
                break;
            }
        }
    }
}
