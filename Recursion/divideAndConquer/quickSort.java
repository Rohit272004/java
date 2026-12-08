public class quickSort {
	public static void sort(int[] nums ,int low ,int high){
		if(low >= high){
			return;
		}
		int pivot = nums[high];
		int j = low, i = low -1;
		while(j<high){
			if(nums[j] <= pivot){
				i++;
				int temp = nums[i];
				nums[i] = nums[j];
				nums[j] = temp ;
			}
			j++;
		}
		int temp = nums[i+1];
		nums[i+1] = nums[high];
		nums[high] = temp;

		sort(nums,low ,i);
		sort(nums,i+2 ,high);
	}
	public static void main(String args[]){
		int[] nums = {1,3,-1,2,-4,10,5};
		for(int num : nums){
			System.out.print(num + " ");
		}
		System.out.println(" ");

	        int high = nums.length-1;
		sort(nums,0 ,high );
		for(int num : nums){
			System.out.print(num + " ");
		}
	}
}
