import java.util.*;
public class EvenAndOddNumber{
    public static String CheckEvenAndOdd(int num){
        int result = num & 1 ;
        if(result == 0) return "even";
        else return "odd";
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check wheter it is even or odd");
        int num = sc.nextInt();
        System.out.println( CheckEvenAndOdd(num) == "even" ? "The number is even" : "The number is odd");
    }
}