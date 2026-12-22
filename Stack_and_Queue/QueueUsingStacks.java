import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStacks {
    private final Deque<Integer> input = new ArrayDeque<>();
    private final Deque<Integer> output = new ArrayDeque<>();

    public void enqueue(int value) {
        input.push(value);
    }

    public int dequeue() {
        moveIfNeeded();
        if (output.isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return output.pop();
    }

    public int peek() {
        moveIfNeeded();
        if (output.isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return output.peek();
    }

    public boolean isEmpty() {
        return input.isEmpty() && output.isEmpty();
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks queue = new QueueUsingStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Front: " + queue.peek());
    }
}
