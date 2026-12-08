public class StringFunctions{
    public static void main (String args[]){
        String str1 = "Pranav";
        String str2 = "Pranav";
        String str3 = new String("Pranav");
        if(str1 == str2 ){
            System.out.println("String1 and String2 are equal");
        }else {
            System.out.println("String1 and String2 are not equal");
        }

        //interning
        if(str1 == str3 ){
            System.out.println("String1 and String2 are equal");
        }else {
            System.out.println("String1 and String2 are not equal"); 
        }

        if(str1.equals(str3) ){
            System.out.println("String1 and String2 are equal");
        }else {
            System.out.println("String1 and String2 are not equal"); 
        }


        //subString Function
        System.out.println("subStrings Function : " + str1.substring(0,4) ); // char from 0 to 3 are only printed
    } 
}