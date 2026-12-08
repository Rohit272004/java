import java.util.*;
public class Palindrome {
    public static boolean checkPalindrome(String str){
        int n = str.length()-1;
        for(int i = 0 ; i < n/2 ; i ++){
            if(str.charAt(i) != str.charAt(n-i)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str ;
        System.out.println("Enter the String to check whether it is palindrome");
        Scanner sc = new Scanner(System.in);
        str = sc.next();
        boolean isPalindrome = checkPalindrome(str);
        System.out.println(isPalindrome ? "String is palindrome": "String is not a palindrome");
    }
}