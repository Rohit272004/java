
public class DiagonalSum {

    public static void calDiagonalSum(int[][] numbers) {
        int sum = 0;
        int rows = numbers.length;
        int cols = numbers[0].length;
        if (rows != cols) {
            return;
        }
        for (int i = 0; i < rows; i++) {
            sum = sum + numbers[i][i];
            int j = numbers.length - i - 1;
            if (i != j) {
                sum = sum + numbers[i][j];
            }
        }
        System.out.print(sum);
    }

    public static void main(String[] args) {
        int numbers[][] = {{1, 4, 9}, {11, 4, 3}, {2, 2, 3}};
        calDiagonalSum(numbers);
    }
}
