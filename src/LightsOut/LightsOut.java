package LightsOut;

import Sudoku.Sudoku1_TheGrid;

import javax.swing.*;
import java.awt.*;

public class LightsOut {
    static int GRID_SIZE = 5;
    public LightsOut() {
        JFrame frame = new JFrame("Sudoku Puzzle");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        GridLayout gl = new GridLayout(GRID_SIZE, GRID_SIZE, 5, 5);
        JPanel buttonPanel = new JPanel(gl);
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                LOButton button = new LOButton();
                buttonPanel.add(button);
            }
        }
        frame.add(buttonPanel);

        // Fit frame to contents
        frame.pack();
    }

    public static void main(String[] args) {
        LightsOut game = new LightsOut();
    }
}
