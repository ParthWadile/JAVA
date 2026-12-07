
public class Perfect_Square_root {

    public static void main(String[] args) {
        int num = 16;
        // take one extra varibale to check for not perfect square
        boolean isPerfectSquare = false;
        for (int i = 1; i < num; i++) {
            if (i * i == num) {
                isPerfectSquare = true;
                System.out.println("Perfect Square");
                break;
            }
        }
        if (!isPerfectSquare) {
            System.out.println("Not Perfect Square");
        }
    }
}
