import java.util.*;
public class ReverseWords {

    public static String reverseWords(String s) {
        // ArrayList <String> strArray =  new ArrayList<>();
        // for(int i = 0 ; i < s.length() ; i++){
        //     StringBuilder sb = new StringBuilder("");
        //     if(s.charAt(i) == ' ') continue;
        //     while(i < s.length() && s.charAt(i) != ' '){
        //         sb.append(s.charAt(i));
        //         i++;
        //     }
        //     strArray.add(sb.toString()+ " ");

        // }

        String[] strArray = s.strip().split("\\s+");
        // int n = strArray.size();
        // for(int i = 0 ; i < n/2 ; i++){
        //     String temp = strArray.get(i);
        //     strArray.set(i,strArray.get(n-1-i));
        //     strArray.set(n-1-i,temp);
        // }
        // StringBuilder answer = new StringBuilder("");
        // for(int i = 0 ; i < n ; i++){
        //     answer.append(strArray.get(i));
        // }
        // return answer.toString().trim();
        StringBuilder sb = new StringBuilder("");
        for(int i = strArray.length -1 ; i > 0 ; i --){
            sb.append(strArray[i] + " ");
        }
        sb.append(strArray[0]);

        return sb.toString();

    }


    public static void main(String args[]){
        String str = "the sky is blue";
        System.out.println(reverseWords(str));
    }
}