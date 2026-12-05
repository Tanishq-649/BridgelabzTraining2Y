import java.util.Scanner;

public class InsertionSort {

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        int[] ids = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee ID: ");
            ids[i] = input.nextInt();
        }

        insertionSort(ids);

        System.out.println("Sorted employee IDs:");

        for (int i = 0; i < n; i++) {
            System.out.print(ids[i] + " ");
        }

        input.close();
    }
}