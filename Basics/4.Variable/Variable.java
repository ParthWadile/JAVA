vclass Variable{
	public static void main(String[] args)
	{
		int balance =2500;
		System.out.println("Current Balance:- " + balance);
		balance +=200;
		System.out.println("Deposite 200:- " + balance);
		balance -=300;
		System.out.println("Windraw 300:- " + balance);
		balance -=180;
		System.out.println("Transfers 180:- " + balance);                             
		balance -=70;
		System.out.println("Maximum Charge 70:- " + balance);
		balance +=300;
		System.out.println("Agin Deposit 300:- " + balance);
		System.out.println("Final Balance:- " + balance);
	}
}