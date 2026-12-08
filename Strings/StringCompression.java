
import java.util.Scanner;

public class StringCompression{
    public static String compress(String str){
        StringBuilder sb = new StringBuilder("");
        Integer count = 1;
        for(int i = 0 ; i < str.length() ; i++){
            while(i< str.length()-1 && str.charAt(i) == str.charAt(i+1)  ){
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count > 1){
                sb.append(count.toString());
                count = 1;
            }

        }
        return sb.toString();
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string to compress");
        String str = sc.next();  //aabbbcc
        System.out.println(compress(str));
        
    }
}