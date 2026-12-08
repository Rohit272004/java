public class BinarySearch{
	public static int Search(int[] nums , int target){
		int low = 0 , high = nums.length -1;
		while(low <= high){
			int mid = low + (high - low) /2 ;
			if(nums[mid] == target){
				return mid ; 
			}
			else if (nums[mid] > target){
				high = mid - 1;
			}else low = mid + 1;
		}
		return -1 ;
	}
	public static void main(String args[]){
		int[] nums = {1,2,3,4,5,6,7,8};
		System.out.println(Search(nums , 4));
		}
	}
