public class Powers{
    public static double calPower(double number , double power){
        if(power == 1) return number;

        double halfPower = calPower(number,power/2);
        double answer = halfPower * halfPower ;
        
        if(power%2 != 0) return number * answer;
        return answer;
    }
    public static void main(String[] args){
        double number = 2.1000;
        double power = -2;
        if(power < 1){
            power = -power;
            number = 1/number;
        }
        System.out.println(calPower(number,power));
    }
}
