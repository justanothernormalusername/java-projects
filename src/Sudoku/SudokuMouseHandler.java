package Sudoku;

import LightsOut.LightsOut;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class SudokuMouseHandler implements MouseListener {
    SudokuGame game;

    public SudokuMouseHandler(SudokuGame game) {
        this.game = game;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        SudokuTile o = (SudokuTile) e.getSource();
        if (!SudokuGame.complete && !o.numVisible) {
            o.setDisplayNum(game.getSelectedNum());
        }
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
