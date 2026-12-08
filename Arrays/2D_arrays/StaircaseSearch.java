
public class StaircaseSearch {

    public static boolean staircaseSearch(int numbers[][],int key) {
        int rowIndex = 0 ;
        int colIndex = numbers[0].length -1 ;
        while(rowIndex < numbers.length && colIndex >= 0){
            if(key == numbers[rowIndex][colIndex]){ 
                System.out.println("Locattion is "+rowIndex+","+colIndex);
                return true;}
            if(key < numbers[rowIndex][colIndex]){
                colIndex--;
            }else {
                rowIndex++;
            }
        }
        System.out.println("Key does not exits");
        return false;
    }

    public static void main(String[] args) {
        int [][]sorted2Dmatrix = {{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        staircaseSearch(sorted2Dmatrix,39);
    }
}
