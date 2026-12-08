public class SortedArray {
    public static Boolean CheckSorted(int []arr , int n){
        if(n == 1){
            return true;
        }
        if(arr[n-1] > arr[n-2]){
            return CheckSorted(arr, n-1);
        }
        return false ;
    }
    public static void main(String[] args) {
        int [] arr = { 1,2,3,10,6,7,9};
        System.out.println(CheckSorted(arr , arr.length));
        }
}