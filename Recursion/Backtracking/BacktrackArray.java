public class BacktrackArray{
	public static void Backtrack(int[] nums , int index){
		if(index == nums.length) {
			printArray(nums);
			return;
		}
		nums[index] = index+1;
		Backtrack(nums,index+1);
		nums[index] = nums[index] - 2;
	}
	public static void printArray(int[] nums){
		for(int num : nums){
			System.out.print(num + " ");
		}
	}
	public static void main (String args[]){
		int nums[] = new int [5];
		Backtrack(nums, 0);
		System.out.println("");
		printArray(nums);
	}
}



