import java.util.Arrays;

// Milestone 4: two products whose prices add up to the bundle price
// Sort, then two pointers: O(n log n)
public class BundleFinder {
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
    }

    public static void main(String[] args) {
        System.out.println(find(new int[]{499, 650, 250, 750, 300, 820}, 1000));
    }
}
