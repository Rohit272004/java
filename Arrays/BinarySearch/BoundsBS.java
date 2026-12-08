public class BoundBS {
	public static int FindLowerBound(int[] nums , int target){
		int low = 0 , high = nums.length -1;
		int LBindex = nums.length;
		while(low <= high){
			int mid = low + (high - low) /2 ;
			if(nums[mid] >= target){
				high = mid - 1;
				LBindex = mid ;
			}else {
				low = mid + 1;
			}
		}
		return LBindex ;

	}
	public static int FindUpperBound(int[] nums , int target){
		int low = 0 , high = nums.length -1;
		int UBindex = nums.length;
		while(low <= high){
			int mid = low + (high - low) /2 ;
			if(nums[mid] > target){
				high = mid - 1;
				UBindex = mid ;
			}else {
				low = mid + 1;
			}
		}
		return UBindex ;
	}
	public static void main (String args[]){
		int[] nums ={1,2,3,4,5,6,6,7,7,7,8,10};
		System.out.println(FindLowerBound(nums , 7 ));
		System.out.println(FindUpperBound(nums, 7));
	}
}
