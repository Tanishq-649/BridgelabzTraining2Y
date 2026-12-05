package arrays_level_1;

import java.util.Scanner;

public class TwoDToOneDArray {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take rows and columns
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate dimensions
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid dimensions.");
            input.close();
            return;
        }

        // Create 2D array
        int[][] matrix = new int[rows][columns];

        // Take matrix elements
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Create 1D array
        int[] array = new int[rows * columns];

        // Initialize index
        int index = 0;

        // Copy 2D array elements into 1D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {

                array[index] = matrix[i][j];
                index++;
            }
        }

        // Display 1D array
        System.out.println("One Dimensional Array:");

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        input.close();
    }
}