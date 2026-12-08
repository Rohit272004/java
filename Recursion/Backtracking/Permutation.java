public class Permutation {
	public static void calculatePermutations(String str,String answer){
		if(str.length() == 0){
			System.out.println(answer);
			return;
		}
		for(int i = 0 ; i < str.length() ; i++){	
			String newStr = str.substring(0,i)+ str.substring(i+1);
			calculatePermutations(newStr,answer + str.charAt(i));
		}
	}

	public static void main(String args[]){
		String str = "abc";
		calculatePermutations(str,"");
	}
}
