public class FindSubsets{
	public static void FindSubsets(String str , int index ,String subSet){
		if(index == str.length()) {
			System.out.println(subSet);
			return;
		}
		char ch = str.charAt(index);
		FindSubsets(str,index+1,subSet+ch);
		FindSubsets(str,index+1,subSet);
	}

	public static void main(String args[]){
		String str = "abc";
		FindSubsets(str,0,"");
	}
}
