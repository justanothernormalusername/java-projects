package Sudoku;

import javax.swing.*;
import java.awt.*;

public class SudokuTile extends JButton {
    private final int num;
    public int visibleNum;
    public boolean numVisible;

    public int getVisibleNum() {
        return visibleNum;
    }

    public SudokuTile(int num, boolean numVisible) {
        this.num = num;
        this.numVisible = numVisible;

        this.setBackground(Color.cyan);
        this.setPreferredSize(new Dimension(50, 50));
        if (numVisible) {
            visibleNum = num;
            this.setText(String.valueOf(num));
        }
    }

    public void setDisplayNum(int num) {
        visibleNum = num;
        this.setText(String.valueOf(num));

        SudokuGame.winCheck();
    }

    @Override
    public String toString() {
        return "[" + num + "]";
    }
}
