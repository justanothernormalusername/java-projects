package Minesweeper;// Marcus Deng
// Creates a 2D matrix with mines (-1) and updated values (ints)

import java.util.ArrayList;
import java.util.Arrays;

public class Minesweeper1_TheGrid {

    public static void constructGrid(int rowNum, int colNum, int[][] grid, int mineNum) {
        ArrayList<Integer> minePos = new ArrayList<>();

        // Generates list of random numbers as mine positions
        while (minePos.size() < mineNum) {
            int randomTile = (int)(Math.random()*rowNum*colNum);
            if (!minePos.contains(randomTile)) {
                minePos.add(randomTile);
            }
        }

        // Turn random numbers into mines on the grid array
        for (Integer mine : minePos) {
            int rowIndex = mine / rowNum;
            int colIndex = mine % colNum;
            grid[colIndex][rowIndex] = -1;

            // Check if against a wall
            boolean up = rowIndex > 0;
            boolean down = rowIndex < 8;
            boolean left = colIndex > 0;
            boolean right = colIndex < 8;

            // Update all 3 upper boxes
            if (up) {
                // Top
                if (grid[colIndex][rowIndex-1] != -1) {
                    grid[colIndex][rowIndex-1]++;
                }
                // Top left
                if (left && grid[colIndex-1][rowIndex-1] != -1) {
                    grid[colIndex-1][rowIndex-1]++;
                }
                // Top right
                if (right && grid[colIndex+1][rowIndex-1] != -1) {
                    grid[colIndex+1][rowIndex-1]++;
                }
            }
            // Update all 3 lower boxes
            if (down) {
                // Bottom
                if (grid[colIndex][rowIndex+1] != -1) {
                    grid[colIndex][rowIndex+1]++;
                }
                // Bottom left
                if (left && grid[colIndex-1][rowIndex+1] != -1) {
                    grid[colIndex-1][rowIndex+1]++;
                }
                // Bottom right
                if (right && grid[colIndex+1][rowIndex+1] != -1) {
                    grid[colIndex+1][rowIndex+1]++;
                }
            }
            // Update left
            if (left && grid[colIndex-1][rowIndex] != -1) {
                grid[colIndex-1][rowIndex]++;
            }
            // Update right
            if (right && grid[colIndex+1][rowIndex] != -1) {
                grid[colIndex+1][rowIndex]++;
            }
        }

        // Fancy print
        for (int[] rowDisplay : grid) {
            System.out.println(Arrays.toString(rowDisplay));
        }
    }

    public static void main(String[] args) {
        int rowNum = 9;
        int colNum = 9;
        int mineNum = 10;

        int[][] grid = new int[rowNum][colNum];
        constructGrid(rowNum, colNum, grid, mineNum);
    }
}
