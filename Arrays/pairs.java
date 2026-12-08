public class pairs {
    public static void main(String args[]){
        int numbers[] = {1,2,3,4,5,6,7,8,9};
        printPairs(numbers);
    }
    public static void printPairs(int numbers[]){
        for(int i = 0 ; i < numbers.length ; i++){
            for(int j = i+1 ; j < numbers.length ; j++){
                System.out.printf("(%d,%d)" ,numbers[i],numbers[j]);
            }
            System.out.println("");
        }
    }
}