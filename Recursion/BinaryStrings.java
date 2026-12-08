public class BinaryStrings{
	public static void printBinaryStrings(int n ,int index , int lastDigit ,String answer ){
		if(index == n) {
			System.out.println(answer);
			return;
		}
		if(lastDigit == 0){
		  	printBinaryStrings(n,index+1,1,answer+"1");
		}
			printBinaryStrings(n,index+1,0,answer+"0");
	}
	public static void main(String args[]){
		int n = 3;
		printBinaryStrings(n ,0,0, new String(""));
	}
}

