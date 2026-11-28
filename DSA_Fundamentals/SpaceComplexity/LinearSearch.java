package SpaceComplexity;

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

        System.out.println(search(arr, 4));
    }
}

/*
SPACE COMPLEXITY ANALYSIS:

Linear Search uses only one extra variable, i,
to iterate through the array.

The input array is not counted as auxiliary space.

No additional array or data structure is created.

Auxiliary Space Complexity = O(1)

It remains constant regardless of input size.
*/