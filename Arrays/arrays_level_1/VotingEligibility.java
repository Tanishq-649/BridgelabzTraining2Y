package arrays_level_1;

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create an array for 10 students
        int[] ages = new int[10];

        // Take input for student ages
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check voting eligibility
        for (int i = 0; i < ages.length; i++) {

            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            }
            else if (ages[i] >= 18) {
                System.out.println("Student with age " + ages[i] + " can vote.");
            }
            else {
                System.out.println("Student with age " + ages[i] + " cannot vote.");
            }
        }

        input.close();
    }
}