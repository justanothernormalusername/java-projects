package LightsOut;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class LOMouseHandler implements MouseListener {
    LightsOut game;

    public LOMouseHandler(LightsOut game) {
        this.game = game;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        LOButton o = (LOButton) e.getSource();
        o.toggleSelect();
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
