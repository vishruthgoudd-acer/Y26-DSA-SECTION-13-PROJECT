import java.util.Arrays;

public class Main {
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
