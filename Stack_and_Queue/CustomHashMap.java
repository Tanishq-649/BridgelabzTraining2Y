public class CustomHashMap {
    private static class Node {
        int key;
        String value;
        Node next;

        Node(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private final Node[] buckets;

    public CustomHashMap(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        buckets = new Node[capacity];
    }

    private int getIndex(int key) {
        return Math.floorMod(Integer.hashCode(key), buckets.length);
    }

    public void put(int key, String value) {
        int index = getIndex(key);
        Node current = buckets[index];

        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Node newNode = new Node(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
    }

    public String get(int key) {
        Node current = buckets[getIndex(key)];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    public void remove(int key) {
        int index = getIndex(key);
        Node current = buckets[index];
        Node previous = null;

        while (current != null) {
            if (current.key == key) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return;
            }

            previous = current;
            current = current.next;
        }
    }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap(10);
        map.put(1, "Apple");
        map.put(2, "Banana");

        System.out.println("Key 1: " + map.get(1));
        map.remove(1);
        System.out.println("Key 1 after deletion: " + map.get(1));
    }
}
