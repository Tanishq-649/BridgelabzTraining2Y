package arrays_level_1;

import java.util.Scanner;

public class NumberCheck {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create an array of 5 integers
        int[] numbers = new int[5];

        // Take input
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Check each number
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {

                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive and Even.");
                } else {
                    System.out.println(numbers[i] + " is Positive and Odd.");
                }

            }
            else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative.");
            }
            else {
                System.out.println(numbers[i] + " is Zero.");
            }
        }

        // Compare first and last elements
        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("First and last elements are Equal.");
        }
        else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("First element is Greater.");
        }
        else {
            System.out.println("First element is Smaller.");
        }

        input.close();
    }
}
