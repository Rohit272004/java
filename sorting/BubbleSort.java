public class BubbleSort {
    public static void main(String args[]){
        int numbers[] = {2,5,7,9,1,3};
        // int numbers[] = {1,2,3,4,5,6,7,8};
        bubbleSort(numbers);
        for(int i = 0 ; i < numbers.length ; i++){
            System.out.print(numbers[i]+" ");
        }
    }
    public static void bubbleSort(int [] numbers){
        int n = numbers.length ;
        int swapCount = 0 ;
        for(int i = 0 ; i < n-1 ; i ++){
            for(int j = 0 ; j < n-1-i ; j++){
                if(numbers[j] > numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                    swapCount++;
                }
            }
            if(swapCount == 0 ){
                return;
            }
        }
        System.out.println("Swapped");
    }

}