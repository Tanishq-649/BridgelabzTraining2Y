package arrays_level_1;

import java.util.Scanner;

public class FizzBuzz {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate input
        if (number <= 0) {
            System.out.println("Invalid Number.");
            input.close();
            return;
        }

        // Create a String array
        String[] results = new String[number + 1];

        // Store FizzBuzz results
        for (int i = 0; i <= number; i++) {

            if (i == 0) {
                results[i] = "0";
            }
            else if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            }
            else if (i % 3 == 0) {
                results[i] = "Fizz";
            }
            else if (i % 5 == 0) {
                results[i] = "Buzz";
            }
            else {
                results[i] = String.valueOf(i);
            }
        }

        // Display results
        for (int i = 1; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        input.close();
    }
}