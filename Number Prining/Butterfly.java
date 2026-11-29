public class Butterfly {
    public static void main(String[] args) {
        int n=4;

        for(int i=1;i<n*2;i++){
            for(int j=1;j<n*2;j++){
                if(i>=j && i+j<=n*2 ||i+j>=n*2 && i<=j){
                    System.out.print(1);
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();
        }
    }
}
