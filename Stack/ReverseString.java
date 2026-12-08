
import java.util.*;

public class ReverseString{

     public static void pushBottom(Stack<Character> s ,char data){
        if(s.isEmpty()){
            s.push(data);
            return ;
        }
        char top =   s.pop();
        pushBottom(s, data);
        s.push(top);

    }

    public static void reverse(Stack<Character> s){
        if(s.isEmpty()){
            return;
        }
        char top = s.pop();
        reverse(s);
        pushBottom(s,top);

    }
    public static void main(String[] args) {
        String str = "abcde";
        StringBuilder answer = new StringBuilder("");
        
        Stack<Character> s = new Stack<>();
        int i = 0 ;
        while(i < str.length()){
            s.push(str.charAt(i));
            i++;
        }
        reverse(s);
        System.out.println(s);
    }
}