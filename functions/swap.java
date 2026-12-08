import java.util.*;

public class swap {
    public static void swap(int a , int b){
            int temp = a;
            a = b;
            b = temp;
            
            System.out.println("After swap: a = " + a + ", b = " + b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            
            System.out.print("Enter second number: ");
            int b = sc.nextInt();
            
            System.out.println("Before swap: a = " + a + ", b = " + b);
            
        }
}
//arguments are passed by call by value the original variable value is not changed