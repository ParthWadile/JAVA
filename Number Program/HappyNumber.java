public class HappyNumber {
	public static void main(String[] args) {
	int num=2;
	int sq=0;
    int sum=0;
    while(num!=1 && num!=4){
        sum=0;
	while(num>0) {
			int ld =num%10;
			sq=ld*ld;
			sum=sum+sq;
            num=num/10;
		}
		num=sum;
    }
        if(num==1) {
			System.out.println("Happy Number");
		}
		else{
			System.out.println("Not Happy Number");
		}
}
}
