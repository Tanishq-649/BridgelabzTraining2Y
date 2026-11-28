package SpaceComplexity;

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
SPACE COMPLEXITY ANALYSIS:

Iterative Binary Search uses three extra variables:
low, high, and mid.

It does not create any additional array
or use recursion.

The number of variables remains constant.

Auxiliary Space Complexity = O(1)
*/
