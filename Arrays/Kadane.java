public class Kadane{
    public static void main(String args[]){
        int numbers [] = {-2,-3,4,-1,-2,1,5,-3};
        int maxSubArraySum = kadane(numbers) ;
        System.out.println(maxSubArraySum);
    }
    public static int kadane(int numbers[]){
        int currentSum = 0 ;
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0 ; i < numbers.length ; i++){
            currentSum = numbers[i] + currentSum ;
            if(currentSum < 0){
                currentSum = 0 ;
            }
            maxSum = Math.max(maxSum,currentSum);
        }
        return maxSum ;
    }
}