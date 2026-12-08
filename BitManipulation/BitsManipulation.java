import java.util.*;
public class BitsManipulation{
    public static int clearIbits(int num , int i ){
        int bitMask = ~0 << i ;
        return num & bitMask;
    }

    public static int clearRangeOfBits(int num , int i , int j){
        int a = (~0) << j+1;
        int b = (1<<i)-1 ; //numbers of 1's = 2 ^ n - 1 (also odd numbers)
        int bitMask = a | b ;
        return num & bitMask;
    }

    public static Boolean CheckIfPowerOf2(int num){
        return (num & num-1) == 0;
    }

    public static int CountSetBits(int num){
        int count = 0 ;
        // while(num > 0){
        //     if( (num & 1) == 1) count ++;
        //     num = num >>1;

        // }
        // return count ;

         while (num > 0) {
            num &= (num - 1);  // Turn off the rightmost set bit
            count++;  // Increment the count
        }
        return count ;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.print("Enter the index: ");
        int index = sc.nextInt();

        System.out.println(clearIbits(num , index));

        System.out.println(clearRangeOfBits(num,2,4));

        System.out.println(CheckIfPowerOf2(num));

        System.out.println(CountSetBits(num));
    }
}
