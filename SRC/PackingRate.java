// Milestone 5: smallest packing rate so that all warehouses are done in the hours given
// Warehouses are packed one after another. Binary search on the answer: O(n log V)
public class PackingRate {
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
    }

    public static void main(String[] args) {
        System.out.println(minRate(new int[]{120, 45, 300, 80}, 6));
    }
}
