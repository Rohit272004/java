public class SlidingWindowBasics{

    public static int maxSubArraySum(int [] nums ,int k){
        int maxSum = 0 ;
        int currentSum = 0 ;
        for(int i = 0 ; i < k; i++){
            currentSum += nums[i];
        }
        for(int i = 1 ; i <= nums.length - k ; i++ ){
            currentSum = currentSum - nums[i-1] + nums[i+k-1];
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
    public static void main(String args[]){
        int[] nums = {100,200,300,400};
        System.out.println(maxSubArraySum(nums,2));
    }
}