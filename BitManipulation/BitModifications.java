import java.util.*;
public class BitModifications {

    public static int getIthBit(int num , int ithIndex){
        int bitMask = 1<<ithIndex;
        int result = num & bitMask ;
        if(result == 0 ) return 0 ;
        else return 1 ;
    }

    public static int setIthBit(int num , int ithIndex){
        int bitMask = 1<<ithIndex;
        int result = num | bitMask ;
        return result;
    }

    public static int clearIthBit(int num , int ithIndex){
        int bitMask = ~(1<<ithIndex);
        int result = num & bitMask ;
        return result;
    }

    public static int updateIthBit(int num , int index , int bitValue){
        num = clearIthBit(num,index);
        int bitMask = bitValue << index ;
        return num | bitMask;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        System.out.print("Enter the index: ");
        int index = sc.nextInt();

        //getIthBit
        System.out.println("The "+index+"th bit is : "+getIthBit(num , index) );

        //setIthBit to 1 ;
        System.out.println(setIthBit(num,index));

        //clear Ith Bit ;
        System.out.println(clearIthBit(num , index));

        //update Ith Bit ;
        System.out.println(updateIthBit(num ,index ,1));
    }
}