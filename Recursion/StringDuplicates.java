public class StringDuplicates{
    // public static String RemoveDuplicates(String str){
    //     StringBuilder sb = new StringBuilder("");
    //     int[] charArray = new int[26]; 
    //     for(int i  = 0 ; i < str.length() ; i++){
    //         int charIndex = str.charAt(i) - 'a';
    //         if(charArray[charIndex] == 0){
    //             charArray[charIndex] = 1 ;
    //             sb.append(str.charAt(i));
    //         }
    //     }
    //     return sb.toString();
    // }

    //recursion 
    public static String RemoveDuplicates(String str , int[] charArray , StringBuilder sb,int index){
        if(index == str.length()){
            return sb.toString();
        }
        int charIndex = str.charAt(index) - 'a';
        if(charArray[charIndex] == 0){
            charArray[charIndex] = 1;
            sb.append(str.charAt(index));
        }
        return RemoveDuplicates(str,charArray,sb,index+1);
    }
    public static void main(String args[]){
        String str = "apnacollege";
        StringBuilder sb = new StringBuilder("");
        // System.out.println(RemoveDuplicates(str));

        int index = 0;
        int[] charArray = new int[26]; 
        System.out.println(RemoveDuplicates(str,charArray,sb,index));
    }
}