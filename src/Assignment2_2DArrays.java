// Marcus Deng
// Calculates number of times input target appears in a preset 2d matrix with a count method

import java.util.Scanner;

public class Assignment2_2DArrays {

    public static int count(int[][] arr, int targetNum) {
        // Finds the number of targetNum in the input 2d matrix
        int numCount = 0;
        // Use for each loops to loop over array elements
        for (int[] ints : arr) {
            for (int anInt : ints) {
                if (anInt == targetNum) {
                    // Add to the count when an element is matched
                    numCount++;
                }
            }
        }
        return numCount;
    }

    public static void main(String[] args) {
        // Define the 2d array
        int[][] twoDArray= {
                {5, 3, 3, 2, 4, 4},
                {3, 3, 4, 4, 2, 4},
                {1, 4, 1, 2, 4, 2},
                {3, 4, 1, 3, 2, 3},
                {4, 3, 2, 4, 4, 4},
                {2, 3, 5, 2, 3, 1}
        };

        // Handle user input
        Scanner scannerObj = new Scanner(System.in);
        System.out.print("Input a target number: ");

        // Uses input target to calculate the times it appears in the matrix
        String targetNum = scannerObj.nextLine();
        System.out.println("This number appears " + count(twoDArray, Integer.parseInt(targetNum)) + " times in the matrix");
    }
}
