public class mergeSort {
	public static void MergeSort(int[] nums ,int start , int end){
		if(start >=  end ) return ; 
		int mid = start + (end - start)/2;
		MergeSort(nums , start,mid);
		MergeSort(nums,mid+1,end);
		merge(nums,start,mid ,end);
	}
	public static void merge(int [] nums,int start,int mid ,int end){
		int size = end - start + 1;
		int i = start ;
		int j = mid+1;
		int k = 0 ;
		int [] temp = new int[size];
		while(i <= mid && j<= end){
			if(nums[i] <= nums[j]){
				temp[k] = nums[i];
				i++;
			}
			else{
				temp[k] = nums[j];
			       	j++;
			}
			k++;
		}
		while(i<= mid){
			temp[k] = nums[i];
			i++;
			k++;
		}
		while(j<=end){
			temp[k] = nums[j];
			j++;
			k++;
		}
		for(int tempIndex = 0 ; tempIndex < size ; tempIndex++){
			nums[start + tempIndex] = temp[tempIndex];
		}
	}
					
	public static void main(String args[]){
		int [] nums = {1,4,2,5,6,8,-1};
		MergeSort(nums ,0 ,nums.length -1);
		for(int num : nums){
			System.out.print(num + " ");
		}
	}
}
