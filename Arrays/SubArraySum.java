public class SubArraySum{
    public static void main(String args[]){
        int numbers[] = {1,2,3,4,5,6};
        subArraySum(numbers);
    }
    public static void subArraySum(int numbers[]){
        int sum = 0 ;
        for(int i = 0 ; i < numbers.length ; i++){
            for(int j = i ; j < numbers.length; j++){
                int  currentSum = 0 ;
                for(int k = i ; k <= j ; k++){
                    currentSum = currentSum + numbers[k] ;
                    if(currentSum > sum){
                        sum = currentSum ;
                    }
                }
                System.out.print(currentSum + ",");
            }
            System.out.println(" ");
        }
        System.out.println("Max sum is "+ sum);
    }
}