

public class PrefixSum {
     public static void main(String[] args) {
        int numbers[] = {1,4,6,7,2};
        int maxSum = prefixSum(numbers);
        System.out.println(maxSum);
    }
    public static int prefixSum(int numbers[]){
        int prefixSum [] = new int[numbers.length];
        prefixSum[0] = numbers[0];
        for(int i = 1 ; i < numbers.length ; i++){
            prefixSum[i] = prefixSum[i-1] + numbers[i];
        }
        
        int currentSum ;
        int maxSum = Integer.MIN_VALUE ;
        for(int i = 0 ; i < numbers.length ; i++){
            for(int j = i ; j < numbers.length ; j++){
                currentSum = (i == 0) ? prefixSum[j] : prefixSum[j] - prefixSum[i-1];
                if(maxSum < currentSum) maxSum = currentSum ;
            }
    }
        return maxSum;
}
}