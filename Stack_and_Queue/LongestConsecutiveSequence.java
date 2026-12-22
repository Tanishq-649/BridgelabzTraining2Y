import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    private static int longestConsecutive(int[] arr) {
        Set<Integer> numbers = new HashSet<>();
        for (int value : arr) {
            numbers.add(value);
        }

        int longest = 0;

        for (int value : numbers) {
            if (!numbers.contains(value - 1)) {
                int current = value;
                int length = 1;

                while (numbers.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive sequence length: "
                + longestConsecutive(arr));
    }
}
