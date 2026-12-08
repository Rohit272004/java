public class SelectionSort{
    public static void main(String args[]){
        int numbers [] = {1,45,67,2,23,90,32};
        selectionSort(numbers);
        // insertionSort(numbers);
        for(int i = 0 ; i < numbers.length ; i++){
            System.out.print(numbers[i]+" ");
        }
    }
    public static void selectionSort(int [] numbers){
        int n = numbers.length;
        for(int i = 0 ; i < n -1 ; i++){
            int min = numbers[i];
            int loc = i ;
            for(int j = i +1 ; j < n ; j++){
                if(min > numbers[j]){
                    min = numbers[j];
                    loc = j ;
                }
            }
            int temp = numbers[i];
            numbers[i] = numbers[loc];
            numbers[loc] = temp;
        }
    }
    public static void insertionSort(int numbers[]){
        for(int i = 1 ; i < numbers.length ; i++){
            int current = numbers[i];
            int j = i-1;
            while(j>=0 && numbers[j] > current){
                numbers[j+1] = numbers[j];
                j--;
            }
            numbers[j+1] = current;
        }
    }
}