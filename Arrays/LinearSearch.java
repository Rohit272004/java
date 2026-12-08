public class LinearSearch {
    public static int LinearSearch(int numbers[],int key){
        for(int i = 0 ; i < numbers.length ; i++){
            if(key == numbers[i]){
                return i ;
            }
        }
        return -1 ;
    }
    public static void main(String arg[]){
        int numbers[] = {1,4,67,18,67,34,7810,45,36};
        int index = LinearSearch(numbers, 65);
        if(index == -1){
            System.out.println("Key not found");
        }
        else {
            System.out.println("Ley found at index "+ index);
        }
    }
}