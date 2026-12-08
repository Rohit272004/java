
import java.util.Scanner;

public class ConvertUppercase {

    // First letter to upper case
    public static String convert(String str){
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        for(int i = 1 ; i < str.length() ; i++){
            if(str.charAt(i) == ' '){
                sb.append(str.charAt(i));
                ch = Character.toUpperCase(str.charAt(++i));
                sb.append(ch);
            }else {
                sb.append(str.charAt(i));
            }
        }
        String answer = sb.toString();
        return answer;
    }
    public static void main(String args[]){
        System.out.println("Enter the string");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(convert(str));
    }
}