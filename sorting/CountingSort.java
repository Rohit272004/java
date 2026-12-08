public class CountingSort{
    public static void main(String[] args) {
        int numbers [] = {1,45,67,2,23,90,32};
        countingSort(numbers);
        for(int i = 0 ; i < numbers.length ; i++){
            System.out.print(numbers[i]+" ");
        } 
    }
    public static void countingSort(int [] numbers){
        int n = numbers.length;

        //find the maxVlaue to define the length of count Array
        int maxValue = Integer.MIN_VALUE;
        for(int i = 0 ; i < n ; i ++){
            maxValue = Math.max(maxValue, numbers[i]);
        }
        int [] count = new int[maxValue+1];

        //for each index of count based on numbers array increment the count value
        for(int i = 0 ; i < n ; i++){
            count[numbers[i]]++;
        }

        //
        int j = 0;
        for(int i = 0 ; i < count.length ; i ++){
            while(count[j] > 0){
                numbers[j] = i;
                j++;
                count[i]--;
            }
        }
    }
}