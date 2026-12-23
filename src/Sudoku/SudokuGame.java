package Sudoku;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class SudokuGame {
    public static final int[][] sudokuSolution = {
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
    // A 2d array of booleans mapping initial values to sudokuSolution
    public static final boolean[][] sudokuShow = {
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

    // A 2d array of JButtons for each square
    public static final int GRID_SIZE = sudokuSolution.length;
    public static SudokuTile[][] tileArray = new SudokuTile[GRID_SIZE][GRID_SIZE];
    private int selectedNum;
    public static boolean complete = false;
    public static JFrame frame;

    public int getSelectedNum() {
        return selectedNum;
    }

    public void setSelectedNum(int num) {
        selectedNum = num;
    }

    public SudokuGame() {
        frame = new JFrame("Sudoku Puzzle");
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Prints formatted solution
        printInit();

        // Creates main Sudoku board
        GridLayout gl = new GridLayout(GRID_SIZE / 3, GRID_SIZE / 3, 5, 5);
        JPanel panelPanel = new JPanel(gl);
        for (int r = 0; r < GRID_SIZE / 3; r++) {
            for (int c = 0; c < GRID_SIZE / 3; c++) {
                JPanel buttonPanel = new JPanel(gl);
                for (int tr = 0; tr < GRID_SIZE / 3; tr++) {
                    for (int tc = 0; tc < GRID_SIZE / 3; tc++) {
                        int row = r * GRID_SIZE / 3 + tr;
                        int col = c * GRID_SIZE / 3 + tc;
                        SudokuTile tile = new SudokuTile(sudokuSolution[row][col], sudokuShow[row][col]);

                        tile.addMouseListener(new SudokuMouseHandler(this));
                        buttonPanel.add(tile);
                        tileArray[row][col] = tile;
                    }
                }
                buttonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                panelPanel.add(buttonPanel);
            }
        }
        frame.add(panelPanel);

        // Creates Numpad
        JPanel padPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 0; i < 9; i++) {
            NumpadButton button = new NumpadButton(i+1);

            button.addMouseListener(new NumpadMouseHandler(this));
            padPanel.add(button);
        }
        frame.add(padPanel);

        // Fit frame to contents
        frame.pack();
    }

    // Method to pretty print initial values of sudoku puzzle
    public static void printInit() {
        for (int i = 0; i < sudokuSolution.length; i++) {
            for (int j = 0; j < sudokuSolution.length; j++) {
                if (sudokuShow[i][j]) {
                    System.out.print(sudokuSolution[i][j] + "  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.print("\n");
        }
    }

    public static void winCheck() {
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                if (tileArray[r][c].getVisibleNum() != sudokuSolution[r][c]) {
                    return;
                }
            }
        }
        complete = true;

        JLabel winLabel = new JLabel("You Win!!");
        winLabel.setFont(winLabel.getFont().deriveFont(50f));
        frame.add(winLabel);
        frame.pack();
    }

    public static void main(String[] args) {
        SudokuGame game = new SudokuGame();
    }
}
