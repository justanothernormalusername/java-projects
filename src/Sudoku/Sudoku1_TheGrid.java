package Sudoku;

public class Sudoku1_TheGrid {
    public static final int[][] sudoku_solution = {
            {3, 4, 9, 5, 8, 1, 7, 2, 6},
            {8, 7, 1, 2, 9, 6, 3, 4, 5},
            {2, 5, 6, 7, 4, 3, 8, 9, 1},
            {1, 3, 2, 8, 6, 5, 4, 7, 9},
            {5, 9, 8, 3, 7, 4, 1, 6, 2},
            {7, 6, 4, 1, 2, 9, 5, 3, 8},
            {4, 2, 7, 6, 5, 8, 9, 1, 3},
            {9, 1, 5, 4, 3, 2, 6, 8, 7},
            {6, 8, 3, 9, 1, 7, 2, 5, 4}
    };
    // A 2d array of booleans mapping initial values to sudoku_solution
    public static final boolean[][] sudoku_show = {
            {true, false, false, false, false, true, true, false, false},
            {false, true, false, false, false, false, true, true, false},
            {false, false, false, false, false, true, false, true, false},
            {false, false, true, false, false, false, true, true, false},
            {false, false, false, true, false, false, true, false, true},
            {true, true, false, true, false, true, false, true, false},
            {false, false, false, false, true, false, false, true, true},
            {true, true, false, false, false, false, false, false, false},
            {true, true, true, true, false, false, false, false, true}
    };

    // Method to pretty print initial values of sudoku puzzle
    public static void print_init() {
        for (int i = 0; i < sudoku_solution.length; i++) {
            for (int j = 0; j < sudoku_solution.length; j++) {
                if (sudoku_show[i][j]) {
                    System.out.print(sudoku_solution[i][j] + "  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.print("\n");
        }
    }

    public static void main(String[] args) {
        print_init();
    }
}
