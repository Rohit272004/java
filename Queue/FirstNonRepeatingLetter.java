
import java.util.*;

public class FirstNonRepeatingLetter{

    public static void findFirstNonRepeatingLetter(String str){
        Queue<Character> q = new LinkedList<>();

        int [] frequencyArray = new int[26];
        for(int i = 0 ; i < str.length() ;i++){

            int index = str.charAt(i) - 'a';
            frequencyArray[index]++;
            q.add(str.charAt(i));

            while(!q.isEmpty() && frequencyArray[q.peek()-'a'] > 1){
                    q.remove();
            }

            if(q.isEmpty()){
                System.out.println(-1);
            }else{
                System.err.println(q.peek());
            }
        
        }
        System.out.println("");

    }
    public static void main(String[] args) {
        String str = "abbccdae";

        findFirstNonRepeatingLetter(str);
    }
}