public class Introduction{

    public static int BinaryToDecimal(String BinaryCode){
        int power = 0 ;
        int decimalValue = 0 ;
        for(int i = BinaryCode.length()-1 ; i >= 0 ; i--){
            int digit = BinaryCode.charAt(i) - '0';
            decimalValue += digit * Math.pow(2,power);
            power++;
        }
        return decimalValue;
    }
    public static String DecimalToBinary(int num){
        StringBuilder result = new StringBuilder("");
        while(num > 0){
            Integer remainder = num%2;
            num = num / 2;
            result.append(remainder);
        }
        return result.reverse().toString();
    }

    public static void main(String args[]){

        System.out.println("DecimalToBinary of 5 " + DecimalToBinary(5) );
        System.out.println("Binary to Decimal of 0010 : " + BinaryToDecimal("0010"));

        // and operator 
        System.out.println(5&3);

        //Or operator 
        System.out.println(5|3);

        //XOR operatro 
        System.out.println(5^3);

        // negation (Ones complement)
        System.out.println(~5); // Int in java is 32bits show the leading bits also get complemented

        //leftshift and RightShift;
        System.out.println(5<<3); //formula a<<b = a * 2^b
        System.out.println(5>>3); //formula a>>b = a / 2^b 

        //left shift means add zeros after moving to left 0000 0101 --> 0010 1000
        //right shift means discard the bits from the right 0000 0101 --> 0000 0000
    }
}