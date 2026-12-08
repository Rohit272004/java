public class SubArray{
    public static void main(String[] args) {
        int numbers[] = {1,2,3,4,5,6};
        printSubArray( numbers);
    }
    public static void printSubArray(int numbers[]){
        for(int i = 0 ; i < numbers.length ; i++){
            for(int j = i ; j < numbers.length ; j++){
                System.out.print("(");
                for(int k = i; k <= j; k++){
                    System.out.print(numbers[k]);
                }
                System.out.print(")");
            }
            System.out.println("");
        }
    }
}