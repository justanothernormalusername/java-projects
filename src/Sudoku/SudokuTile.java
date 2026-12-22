package Sudoku;

import javax.swing.*;
import java.awt.*;

public class SudokuTile extends JButton {
    public SudokuTile() {
        this.setBackground(Color.cyan);
        this.setPreferredSize(new Dimension(50, 50));
    }

    @Override
    public String toString() {
        return "[Tile]";
    }
}
