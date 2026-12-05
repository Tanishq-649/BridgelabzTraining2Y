package strings_level_3;

import java.util.Scanner;

public class BMICalculator {

    public static String getBMIStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 40) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static String[][] calculateBMI(double[][] people) {
        String[][] result = new String[10][4];

        for (int i = 0; i < 10; i++) {
            double weight = people[i][0];
            double height = people[i][1] / 100.0;
            double bmi = weight / (height * height);

            result[i][0] = String.valueOf(people[i][1]);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.format("%.2f", bmi);
            result[i][3] = getBMIStatus(bmi);
        }

        return result;
    }

    public static void displayResult(String[][] result) {
        System.out.printf("%-12s %-12s %-12s %-15s%n",
                "Height(cm)", "Weight(kg)", "BMI", "Status");

        for (int i = 0; i < result.length; i++) {
            System.out.printf("%-12s %-12s %-12s %-15s%n",
                    result[i][0], result[i][1],
                    result[i][2], result[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] people = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            people[i][0] = input.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = input.nextDouble();
        }

        String[][] result = calculateBMI(people);
        displayResult(result);

        input.close();
    }
}
