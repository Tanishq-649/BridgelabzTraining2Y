package arrays_level_1;

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create an array for 11 players
        double[] heights = new double[11];

        // Take input for player heights
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
        }

        // Calculate sum of heights
        double sum = 0.0;

        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Calculate mean height
        double mean = sum / heights.length;

        // Display mean height
        System.out.println("Mean Height of Football Team: " + mean);

        input.close();
    }
}