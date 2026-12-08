

public class InsertionSort{
    public static void main(String args[]){
        int numbers[]= {2,4,3,1};
        insertionSort(numbers);
        // selectionSort(numbers);
        for(int i = 0 ; i < numbers.length ; i++){
            System.out.print(numbers[i]+" ");
        }
    }
    public static void insertionSort(int []numbers){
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
    public static void selectionSort(int [] numbers){
        for(int i = 0 ; i < numbers.length - 1 ; i ++){
            int minVal = numbers[i];
            int location = i ;
            for(int j = i+1 ; j < numbers.length ; j++){
                if(minVal > numbers[j]){
                    minVal = numbers[j];
                    location = j;
                }
                int temp = numbers[i];
                numbers[i] = numbers[location];
                numbers[location] = temp;
            }
        }
    }
}