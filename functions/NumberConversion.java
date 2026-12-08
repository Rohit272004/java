import java.util.*;

public class NumberConversion {

    public static int decimalBinary(int num){
        int binary = 0 ;
        int power = 0 ;
        while(num > 0){
            int rem = num % 2 ;
            binary = binary + (rem * (int)Math.pow(10, power));
            num = num / 2 ;
            power++;
        }
        return binary;
    }

    public static int binaryDecimal(int num){
        int decimal = 0 ;
        int power = 0 ;
        while (num > 0 ){
            int rem = num % 10 ;
            decimal = decimal + (rem * (int)Math.pow(2,power));
            num = num / 10 ;
            power++;
        }
        return decimal;
    }
    
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the decimal number ");
        int decimal = sc.nextInt();
        int binary  = decimalBinary(decimal);
        System.out.println("Binary number is "+ binary);

        System.out.print("Enter the binary Number ");
        binary = sc.nextInt();
        decimal = binaryDecimal(binary);
        System.out.println("Decimal number is "+ decimal);
    }
}