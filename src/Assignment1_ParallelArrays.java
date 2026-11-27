// Marcus Deng
// Calculates employee pay using the calculatePay method and parallel arrays

import java.text.DecimalFormat;

public class Assignment1_ParallelArrays {

    public static double calculatePay(int hours, double wage) {
        // Returns the total pay for the hours worked
        return hours * wage;
    }

    public static void main(String[] args) {
        // Define preset values
        int[] employeeNum = {21345, 51571, 39521, 69578, 52743};
        double[] hourlyWage = {25, 18.5, 21.25, 30.75, 28};
        int[] hoursWorked = {40, 44, 35, 32, 48};

        // New decimal formatting for money values
        DecimalFormat df = new DecimalFormat("0.00");

        // Iterate through each employee, printing their information
        for (int i = 0; i < hourlyWage.length; i++) {
            System.out.println("Employee #" + employeeNum[i] +
                    " worked " + hoursWorked[i] + " hours this week at $" + df.format(hourlyWage[i]) +
                    " per hour and earned $" + df.format(calculatePay(hoursWorked[i], hourlyWage[i]))
            );
        }
    }
}
