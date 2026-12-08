
public class SpiralMatrix {
    public static void printSpiralMatrix(int [][]numbers){
        int rowStart = 0, rowEnd = numbers.length - 1;
        int colStart = 0, colEnd = numbers[0].length - 1;
        
        while (rowStart <= rowEnd && colStart <= colEnd) {
            //UP
            for (int i = colStart; i <= colEnd; i++) {
                System.out.print(numbers[rowStart][i] + " ");
            }
            
            // left
            for (int i = rowStart+1; i <= rowEnd; i++) {
                System.out.print(numbers[i][colEnd] + " ");
            }
            
            // bottom
                for (int i = colEnd-1; i >= colStart; i--) {
                    if(rowStart == rowEnd) break;
                    System.out.print(numbers[rowEnd][i] + " ");
            }
            
            // Left
                for (int i = rowEnd-1; i >= rowStart+1; i--) {
                    if(colStart == colEnd) break;
                    System.out.print(numbers[i][colStart] + " ");
                }

            rowStart++;
            colStart++;
            rowEnd--;
            colEnd--;
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        int numbers[][] = { {1,4,9},{11,4,3},{2,2,3},{2,2,8} };
        printSpiralMatrix(numbers);
    }
}
