public class Occurence{
    public static int FindFirstOccurence(int [] arr , int index ,int target){
        if(index >= arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        else {
            return FindFirstOccurence(arr,index+1,target);
        }
    }

    public static int FindOccurence(int [] arr , int index ,int target){
        if(index >= arr.length){
            return -1;
        }
        if(arr[index] == target){
            System.out.println(index+",");
        }
            return FindOccurence(arr,index+1,target);
    }
    public static void main(String args[]){
        int [] arr = {1,3,6,2,7,3,9};
        int index = 0 ;
        int target = 3;
        // System.out.println(FindFirstOccurence(arr , index , target)); 
        FindOccurence(arr,index,target);   
    }
}