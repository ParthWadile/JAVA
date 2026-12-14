class NumCountPrint{
	public static void main(String [] args){
	int num =123;
	int count=0;

	while (num>0){
    int lastdigit = num %10; // get last digit
	num = num /10;       //remoev last digit
	count++;
}
	System.out.println(count);
	}
}
/*first compare 123 
then 12 
then 1
then 0

cout will o
1
2
3*/