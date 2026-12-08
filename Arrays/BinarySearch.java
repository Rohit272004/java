public class BinarySearch {

    public static int BinarySearch(int numbers[] ,int key){
        int start = 0 , end = numbers.length -1;
        while (start <= end){
            int mid = (start + end)/2;
            if(numbers[mid] == key){
                // return ++mid ; additional index count starts from 1
                return mid ; 
            }
            if(numbers[mid] < key){
                start = mid + 1;
            }
            else {
                end = mid -1 ;
            }
        }
        return -1 ;
    }
    public static void main(String args[]){
        int numbers[] = {1,4,18,34,54,65 ,78,86};
        int index = BinarySearch(numbers, 86);
        if(index == -1){
            System.out.println("Key not found");
        }
        else {
            System.out.println("Key found at index "+ index);
        }       
    } 
}