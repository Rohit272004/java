import java.util.*;
public class LargestOddInString{
    // public static String findLargestOdd(String str){
    //     Integer largest = -1 ;
    //     for(int i = 0 ; i < str.length(); i++){
    //         int num = str.charAt(i) - '0';
    //         if( (num & 1) != 0 ){
    //            largest = Math.max(largest , num); 
    //         }
    //     }
    //     if(largest == -1){
    //         return "";
    //     }
    //     else {
    //         return largest.toString();
    //     }
    // }


    public static void main(String args[]){
        // System.out.println(findLargestOdd("52"));
        String str = "1235";
        System.out.println(str.charAt(3) % 2 );
    }
}