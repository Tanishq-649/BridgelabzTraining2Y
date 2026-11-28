package TimeComplexity;

public class LinearSearch {

    public static int search(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {8, 61, 2, 3, 4, 0};

        System.out.println(search(arr, 8));
        System.out.println(search(arr, 0));
    }
}

/*
TIME COMPLEXITY ANALYSIS:

1. Best Case:
   Target = 8
   It is found at the first position.
   Only 1 comparison is required.
   Time Complexity = O(1)

2. Worst Case:
   Target = 0
   It is found at the last position.
   All 6 elements are checked.
   Time Complexity = O(n)

   If the target is absent, all n elements are checked.

3. Average Case:
   The target can be located at any random position.
   On average, approximately n/2 comparisons are required.
   Time Complexity = O(n)
*/