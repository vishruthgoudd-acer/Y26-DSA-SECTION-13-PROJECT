import java.util.HashMap;

// Milestone 6: LRU cache using a HashMap and our own doubly linked list, O(1) per operation
public class LruCache {
    private static class Node {
        int page;
        Node prev, next;
        Node(int page) { this.page = page; }
    }

    private final HashMap<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0), tail = new Node(0);
    private final int capacity;

    LruCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    private void unlink(Node n) {
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    private void addFront(Node n) {
        n.next = head.next;
        n.prev = head;
        head.next.prev = n;
        head.next = n;
    }

    boolean visit(int page) {
        Node n = map.get(page);
        if (n != null) {
            unlink(n);
            addFront(n);
            return true;
        }
        if (map.size() == capacity) {
            Node old = tail.prev;
            unlink(old);
            map.remove(old.page);
        }
        n = new Node(page);
        map.put(page, n);
        addFront(n);
        return false;
    }

    static String run(int[] pages, int capacity) {
        LruCache cache = new LruCache(capacity);
        int hits = 0;
        for (int p : pages) if (cache.visit(p)) hits++;
        StringBuilder order = new StringBuilder();
        for (Node n = cache.head.next; n != cache.tail; n = n.next)
            order.append(order.length() == 0 ? "" : ", ").append(n.page);
        return "hits=" + hits + " of " + pages.length + ", final order (most recent first) [" + order + "]";
    }

    public static void main(String[] args) {
        System.out.println(run(new int[]{1, 2, 3, 1, 4, 2, 1, 5, 1}, 3));
    }
}
