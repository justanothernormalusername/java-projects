package Sudoku;

import javax.swing.*;
import java.awt.*;

public class NumpadButton extends JButton {
    private final int buttonNum;

    public NumpadButton(int num) {
        this.buttonNum = num;

        this.setBackground(Color.yellow);
        this.setPreferredSize(new Dimension(50, 50));
        this.setText(String.valueOf(num));
    }

    public int getButtonNum() {
        return buttonNum;
    }
}
