import java.util.Scanner;

public class CountingSort {

    public static void countingSort(int[] ages) {
        int[] count = new int[9];
        int[] output = new int[ages.length];

        for (int i = 0; i < ages.length; i++) {
            count[ages[i] - 10]++;
        }

        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        for (int i = ages.length - 1; i >= 0; i--) {
            output[count[ages[i] - 10] - 1] = ages[i];
            count[ages[i] - 10]--;
        }

        for (int i = 0; i < ages.length; i++) {
            ages[i] = output[i];
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        int[] ages = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter age (10-18): ");
            ages[i] = input.nextInt();

            if (ages[i] < 10 || ages[i] > 18) {
                System.out.println("Invalid age.");
                input.close();
                return;
            }
        }

        countingSort(ages);

        System.out.println("Sorted ages:");

        for (int i = 0; i < n; i++) {
            System.out.print(ages[i] + " ");
        }

        input.close();
    }
}