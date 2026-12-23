package Sudoku;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class NumpadMouseHandler implements MouseListener {
    SudokuGame game;

    public NumpadMouseHandler(SudokuGame game) {
        this.game = game;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        NumpadButton o = (NumpadButton) e.getSource();
        game.setSelectedNum(o.getButtonNum());
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
