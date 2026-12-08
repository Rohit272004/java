import java.util.*;
public class LongestCommonPrefix{
    public static String findLongestPrefix(String[] strArray){
        StringBuilder sb = new StringBuilder("");
        Arrays.sort(strArray);
        int i = 0 ;
        int n = strArray.length;
        while( i < strArray[0].length() && i < strArray[n-1].length()){
            if(strArray[0].charAt(i)== strArray[n-1].charAt(i)){
                sb.append(strArray[0].charAt(i));
            }
            i++;
        }
        return sb.toString();
    }

    public static void main(String args[]){
        String[] strArray = {"flower" , "flight" ,"flow"};
        System.out.println(findLongestPrefix(strArray));
        // Arrays.sort(strArray);
        // System.out.println(Arrays.toString(strArray));
    }
}