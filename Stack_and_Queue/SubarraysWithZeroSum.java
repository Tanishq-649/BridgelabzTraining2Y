import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubarraysWithZeroSum {
    private static void printZeroSumSubarrays(int[] arr) {
        Map<Integer, List<Integer>> prefixIndices = new HashMap<>();
        prefixIndices.computeIfAbsent(0, key -> new ArrayList<>()).add(-1);

        int prefixSum = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (prefixIndices.containsKey(prefixSum)) {
                for (int previousIndex : prefixIndices.get(prefixSum)) {
                    int start = previousIndex + 1;
                    System.out.println("Subarray from index " + start + " to " + i);
                    found = true;
                }
            }

            prefixIndices.computeIfAbsent(prefixSum, key -> new ArrayList<>()).add(i);
        }

        if (!found) {
            System.out.println("No zero-sum subarray found.");
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, -7, 1, 3, 3, 1, -4};
        printZeroSumSubarrays(arr);
    }
}
