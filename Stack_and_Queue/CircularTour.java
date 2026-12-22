import java.util.ArrayDeque;
import java.util.Queue;

public class CircularTour {
    // Each row contains {petrol, distance to next pump}.
    private static int findStartingPoint(int[][] pumps) {
        int n = pumps.length;
        if (n == 0) {
            return -1;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            queue.add(i);
        }

        while (!queue.isEmpty()) {
            int start = queue.remove();
            int petrolLeft = 0;
            boolean possible = true;

            for (int count = 0; count < n; count++) {
                int index = (start + count) % n;
                petrolLeft += pumps[index][0] - pumps[index][1];

                if (petrolLeft < 0) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                return start;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[][] pumps = {
            {6, 4}, {3, 6}, {7, 3}
        };

        int start = findStartingPoint(pumps);
        System.out.println(start == -1
                ? "No possible circular tour"
                : "Starting pump: " + start);
    }
}
