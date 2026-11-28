package TimeComplexity;

public class BinarySearch {

    public static int search(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {0, 2, 3, 4, 8, 61};

        System.out.println(search(arr, 4));
    }
}

/*
TIME COMPLEXITY ANALYSIS:

Array = {0, 2, 3, 4, 8, 61}
Target = 4

Step 1:
low = 0, high = 5
mid = 2
arr[mid] = 3
Target is greater than 3.
New low = 3

Step 2:
low = 3, high = 5
mid = 4
arr[mid] = 8
Target is smaller than 8.
New high = 3

Step 3:
low = 3, high = 3
mid = 3
arr[mid] = 4
Target found!

Worst Case Mathematical Derivation:

After every iteration, the search space
becomes approximately half.

N / 2^k = 1

2^k = N

k = log2(N)

Worst Case Time Complexity = O(log n)
*/