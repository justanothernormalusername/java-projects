import java.text.DecimalFormat;

public class Assignment1_ParallelArrays {

    public static double calculatePay(int hours, double wage) {
        return hours * wage;
    }

    public static void main(String[] args) {
        int[] employeeNum = {21345, 51571, 39521, 69578, 52743};
        double[] hourlyWage = {25, 18.5, 21.25, 30.75, 28};
        int[] hoursWorked = {40, 44, 35, 32, 48};

        DecimalFormat df = new DecimalFormat("0.00");

        for (int i = 0; i < hourlyWage.length; i++) {
            System.out.println("Employee #" + employeeNum[i] +
                    " worked " + hoursWorked[i] + " this week at $" + df.format(hourlyWage[i]) +
                    " per hour and earned $" + df.format(calculatePay(hoursWorked[i], hourlyWage[i])));

        }
    }
}
