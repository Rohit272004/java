public class FactorialRecursion {
	public static int printFactorial(int n){
		if(n == 0 )return 1 ;
		int fact = n * printFactorial(n-1);
	       return fact ;	
	}
	public static void main(String args[]){
		System.out.println(printFactorial(5));
	}
}
