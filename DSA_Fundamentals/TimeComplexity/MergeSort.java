package TimeComplexity;

import java.util.Arrays;

public class MergeSort {

    public static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {

            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }

    public static void main(String[] args) {

        int[] arr = {8, 61, 2, 3, 4, 0};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}

/*
TIME COMPLEXITY ANALYSIS:

Input = {8, 61, 2, 3, 4, 0}

Division Tree:

              [8,61,2,3,4,0]
               /          \
           [8,61,2]      [3,4,0]
            /    \         /    \
          [8]   [61,2]   [3]   [4,0]
                 / \           / \
               [61][2]        [4][0]

Recurrence Relation:

T(n) = 2T(n/2) + O(n)

Recursion Tree Analysis:

Level 0: O(n)
Level 1: O(n)
Level 2: O(n)
Number of levels = log2(n)

Total work = n * log2(n)

Time Complexity = O(n log n)

Best Case  = O(n log n)
Average Case = O(n log n)
Worst Case = O(n log n)
*/
