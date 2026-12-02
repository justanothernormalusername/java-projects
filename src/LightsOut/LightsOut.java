package LightsOut;

import Sudoku.Sudoku1_TheGrid;

import javax.swing.*;
import java.awt.*;

public class LightsOut {
    public LightsOut() {
        JFrame frame = new JFrame("Sudoku Puzzle");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setSize(new Dimension(500, 500));
    }

    public static void main(String[] args) {
        LightsOut game = new LightsOut();
    }
}
