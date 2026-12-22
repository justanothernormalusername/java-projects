package Sudoku;

import javax.swing.*;
import java.awt.*;

public class SudokuTile extends JButton {
    private final int num;
    public boolean numVisible;

    public SudokuTile(int num, boolean numVisible) {
        this.num = num;
        this.numVisible = numVisible;

        this.setBackground(Color.cyan);
        this.setPreferredSize(new Dimension(50, 50));
        if (numVisible) {
            this.setText(String.valueOf(num));
        }
    }

    @Override
    public String toString() {
        return "[" + num + "]";
    }
}
