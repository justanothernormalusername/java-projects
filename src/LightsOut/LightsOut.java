package LightsOut;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class LightsOut {
    static int GRID_SIZE = 10;
    public boolean buttonSelected;
    LOButton[][] buttonArray = new LOButton[GRID_SIZE][GRID_SIZE];
    public LightsOut() {
        JFrame frame = new JFrame("Lights Out Puzzle");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        GridLayout gl = new GridLayout(GRID_SIZE, GRID_SIZE, 5, 5);
        JPanel buttonPanel = new JPanel(gl);
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                LOButton button = new LOButton();
                button.addMouseListener(new LOMouseHandler(this));
                buttonPanel.add(button);
                buttonArray[r][c] = button;
            }
        }
        frame.add(buttonPanel);

        // Fit frame to contents
        frame.pack();
    }

    public static void selectButton(LightsOut game) {
        Random random = new Random();
        int randRow = random.nextInt(GRID_SIZE);
        int randCol = random.nextInt(GRID_SIZE);
        game.buttonArray[randRow][randCol].toggleSelect();
    }

    public static void main(String[] args) {
        LightsOut game = new LightsOut();

        // Schedules selection on regular interval
        Timer timer = new Timer(200, e -> selectButton(game));
        timer.setInitialDelay(0);
        timer.start();
    }
}
