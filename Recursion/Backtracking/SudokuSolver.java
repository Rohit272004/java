public class SudokuSolver {

    public static void main(String args[]) {

        int Sudoku[][] = new int[9][9];

        if (Solve(Sudoku, 0, 0)) {
            printSudoku(Sudoku);
        } else {
            System.out.println("No Solution");
        }
    }

    public static boolean Solve(int[][] Sudoku, int row, int column) {

        if (column > 8) {
            row++;
            column = 0;
        }

        if (row > 8) {
            return true;
        }

        if (Sudoku[row][column] == 0) {

            for (int i = 1; i <= 9; i++) {

                if (isValid(Sudoku, row, column, i)) {

                    Sudoku[row][column] = i;

                    if (Solve(Sudoku, row, column + 1)) {
                        return true;
                    }

                    Sudoku[row][column] = 0; // Backtrack
                }
            }

            return false; // No digit worked

        } else {

            return Solve(Sudoku, row, column + 1);

        }
    }

    public static boolean isValid(int[][] Sudoku, int row, int column, int digit) {

        // Check row
        for (int i = 0; i < 9; i++) {
            if (Sudoku[row][i] == digit)
                return false;
        }

        // Check column
        for (int i = 0; i < 9; i++) {
            if (Sudoku[i][column] == digit)
                return false;
        }

        // Check 3x3 grid
        int gridRow = (row / 3) * 3;
        int gridColumn = (column / 3) * 3;

        for (int i = gridRow; i < gridRow + 3; i++) {
            for (int j = gridColumn; j < gridColumn + 3; j++) {
                if (Sudoku[i][j] == digit) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void printSudoku(int[][] Sudoku) {

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                System.out.print(Sudoku[i][j] + " ");

            }

            System.out.println();
        }
    }
}