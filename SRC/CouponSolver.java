import java.util.Arrays;

// Milestone 2: fewest coupons that add up to an amount (dynamic programming)
// Time O(amount * number of coupons)
public class CouponSolver {
    static int fewest(int[] coupons, int amount) {
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);
        best[0] = 0;
        for (int a = 1; a <= amount; a++)
            for (int c : coupons)
                if (c <= a) best[a] = Math.min(best[a], best[a - c] + 1);
        return best[amount] > amount ? -1 : best[amount];
    }

    public static void main(String[] args) {
        System.out.println(fewest(new int[]{50, 100, 200}, 450));
    }
}
