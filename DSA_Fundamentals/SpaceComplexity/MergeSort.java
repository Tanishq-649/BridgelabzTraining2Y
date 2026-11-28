package SpaceComplexity;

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
SPACE COMPLEXITY ANALYSIS:

1. Extra Memory:
   Merge Sort creates temporary arrays while merging
   the divided subarrays.

   These arrays require O(n) auxiliary space.

2. Recursive Stack:
   Merge Sort divides the array into halves.
   The recursion depth is O(log n).

3. Total Auxiliary Space:
   O(n) + O(log n) = O(n)

Comparison with In-place Sorting:

Insertion Sort:
   Requires O(1) auxiliary space.

Quick Sort:
   Uses less auxiliary memory than Merge Sort
   in typical implementations, but its recursion
   stack requires O(log n) on average and can
   reach O(n) in the worst case.

Merge Sort:
   Requires O(n) auxiliary space for merging.

Conclusion:
   Merge Sort uses more auxiliary memory than
   Insertion Sort and typically more than Quick Sort.
*/
