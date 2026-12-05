package arrays_level_1;

import java.util.Scanner;

public class StoreNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create an array of 10 double values
        double[] numbers = new double[10];

        double total = 0.0;
        int index = 0;

        // Take input until the stopping condition
        while (true) {

            if (index == numbers.length) {
                break;
            }

            System.out.print("Enter a positive number: ");
            double number = input.nextDouble();

            // Stop if number is zero or negative
            if (number <= 0) {
                break;
            }

            // Store number in array
            numbers[index] = number;
            index++;
        }

        // Display numbers and calculate total
        System.out.println("\nEntered Numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        // Display total
        System.out.println("Sum = " + total);

        input.close();
    }
}