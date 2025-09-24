// Marcus Deng
// https://dmoj.ca/problem/ccc15s1
// Takes in first input as the number of following inputs
// Takes in numbers, if number is 0 then remove the last number
// Prints sum

import java.util.Scanner;
import java.util.ArrayList;

public class Assignment3_ArrayLists {

    public static void main(String[] args) {
        // Declaring the scanner object and the first input
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();

        // Declaring the ArrayList
        @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
        ArrayList<Integer> bossNums = new ArrayList<Integer>();
        // Iterating through k times
        for (int i = 0; i < k; i++) {
            // Input for every boss number
            int bossNum = sc.nextInt();
            if (bossNum == 0) {
                // Remove last if number is 0
                bossNums.removeLast();
            } else {
                // Add to list if not 0
                bossNums.add(bossNum);
            }
        }
        // Initialize sum of ArrayList
        int bossSum = 0;

        // Iterate through ArrayList and add to bossSum
        for (Integer bossNum : bossNums) {
            bossSum += bossNum;
        }
        System.out.println(bossSum);
    }
}
