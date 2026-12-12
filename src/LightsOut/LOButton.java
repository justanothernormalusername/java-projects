package LightsOut;

import javax.swing.*;
import java.awt.*;

public class LOButton extends JButton {
    public LOButton() {
        this.setBackground(Color.cyan);
        this.setPreferredSize(new Dimension(50, 50));
    }

    public void toggleSelect() {
        if (getBackground().equals(Color.black)) {
            setBackground(Color.cyan);
        } else {
            setBackground(Color.black);
        }
    }
}
