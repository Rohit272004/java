import java.util.*;
public class ValidAnagram{

    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false ;
        int[] charCount = new int[26];
        for(char ch : s.toCharArray()){
            int index = ch - 'a';
            charCount[index]++;
        }
        for(char ch : t.toCharArray()){
            int index = ch - 'a';
            charCount[index]--;
            if(charCount[index] < 0) return false;
        }
        return true;
    }

    public static boolean CheckAnagram(String s , String a ){
        HashMap <Character ,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch ,map.get(ch)+1);
            }
            else {
                map.put(ch,1);
            }
        }
        for(char ch : a.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
                if(map.get(ch) < 0){
                    return false;
                }
            }else return false ;
        }
        return true;
    }
    public static void main(String args[]){
        String s = "anagram";
        String a = "nagaraa";
        System.out.println((s.length() == a.length())? CheckAnagram(s,a) : false);

        int [] s_tMap = new int[256];
        for(int i = 0 ; i < s_tMap.length ; i++){
            System.out.println(s_tMap[i]);
        }
    }
}