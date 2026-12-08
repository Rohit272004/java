public class Exponentiation {
    public static int CalculateExponent(int num , int power){
        int result = 1 ;
        while(power > 0){
            if((power & 1) != 0 ){
                result = result * num ;
            }
            num = num*num;
            power = power >> 1;
        }
        return result ; 
    }
    public static void main(String args[]){
        System.out.println(CalculateExponent(2,8));
    }
}