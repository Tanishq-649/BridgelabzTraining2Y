import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    private static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> indices = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int needed = target - arr[i];

            if (indices.containsKey(needed)) {
                return new int[] {indices.get(needed), i};
            }

            indices.put(arr[i], i);
        }

        return new int[] {-1, -1};
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        int[] answer = twoSum(arr, target);

        if (answer[0] == -1) {
            System.out.println("No two indices found.");
        } else {
            System.out.println("Indices: " + Arrays.toString(answer));
        }
    }
}
