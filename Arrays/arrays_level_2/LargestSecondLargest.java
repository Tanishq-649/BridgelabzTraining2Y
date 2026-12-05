package arrays_level_2;

import java.util.Scanner;

public class LargestSecondLargest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid Number.");
            input.close();
            return;
        }

        int[] digits = new int[10];
        int index = 0;

        while (number != 0 && index < digits.length) {
            digits[index] = number % 10;
            number /= 10;
            index++;
        }

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest Digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("No second distinct digit.");
        } else {
            System.out.println("Second Largest Digit: " + secondLargest);
        }

        input.close();
    }
}