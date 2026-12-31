import java.util.Arrays;
import java.util.HashMap;

public class groupproject {

    // Milestone 1: count array over user ids. Time O(n + maxId), space O(maxId)
    static class BotDetector {
        static String detect(int[] ids) {
            int max = 0;
            for (int id : ids) max = Math.max(max, id);
            int[] count = new int[max + 1];
            int repeats = 0, distinct = 0, first = -1;
            for (int id : ids) {
                if (count[id] == 0) {
                    distinct++;
                } else {
                    repeats++;
                    if (first == -1) first = id;
                }
                count[id]++;
            }
            return "repeats=" + repeats + ", distinct=" + distinct + ", first repeat=" + first;
        }}

    // Milestone 2: fewest coupons that add up to an amount (dynamic programming)
    // Time O(amount * number of coupons)
    static class CouponSolver {
        static int fewest(int[] coupons, int amount) {
            int[] best = new int[amount + 1];
            Arrays.fill(best, amount + 1);
            best[0] = 0;
            for (int a = 1; a <= amount; a++)
                for (int c : coupons)
                    if (c <= a) best[a] = Math.min(best[a], best[a - c] + 1);
            return best[amount] > amount ? -1 : best[amount];
        }}

    // Milestone 3: units sold between minute l and minute r (both included)
    // Prefix sums: O(n) to build, O(1) per query
    static class RangeSales {
        static int[] solve(int[] units, int[][] queries) {
            int[] prefix = new int[units.length + 1];
            for (int i = 0; i < units.length; i++)
                prefix[i + 1] = prefix[i] + units[i];
            int[] result = new int[queries.length];
            for (int q = 0; q < queries.length; q++)
                result[q] = prefix[queries[q][1] + 1] - prefix[queries[q][0]];
            return result;
        }}

    // Milestone 4: two products whose prices add up to the bundle price
    // Sort, then two pointers: O(n log n)
    static class BundleFinder {
        static String find(int[] prices, int target) {
            int[] a = prices.clone();
            Arrays.sort(a);
            int left = 0, right = a.length - 1;
            while (left < right) {
                int sum = a[left] + a[right];
                if (sum == target) return a[left] + " + " + a[right];
                if (sum < target) left++;
                else right--;
            }
            return "no bundle";
        }}

    // Milestone 5: smallest packing rate so that all warehouses are done in the hours given
    // Warehouses are packed one after another. Binary search on the answer: O(n log V)
    static class PackingRate {
        static int minRate(int[] orders, int hours) {
            int low = 1, high = 1;
            for (int o : orders) high = Math.max(high, o);
            while (low < high) {
                int mid = low + (high - low) / 2;
                long needed = 0;
                for (int o : orders) needed += (o + (long) mid - 1) / mid;
                if (needed <= hours) high = mid;
                else low = mid + 1;
            }
            return low;
        }}

    // Milestone 6: LRU cache using a HashMap and our own doubly linked list, O(1) per operation
    static class LruCache {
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
        }}

    public static void main(String[] args) {
        System.out.println("1. " + BotDetector.detect(new int[]{7, 3, 7, 9, 7, 3, 11, 7}));
        System.out.println("2. " + CouponSolver.fewest(new int[]{50, 100, 200}, 450));
        System.out.println("3. " + Arrays.toString(RangeSales.solve(
            new int[]{120, 340, 560, 410, 220, 90}, new int[][]{{1, 3}, {0, 5}})));
        System.out.println("4. " + BundleFinder.find(new int[]{499, 650, 250, 750, 300, 820}, 1000));
        System.out.println("5. " + PackingRate.minRate(new int[]{120, 45, 300, 80}, 6));
        System.out.println("6. " + LruCache.run(new int[]{1, 2, 3, 1, 4, 2, 1, 5, 1}, 3));
    }
}
