import java.util.Arrays;

// Milestone 3: units sold between minute l and minute r (both included)
// Prefix sums: O(n) to build, O(1) per query
public class RangeSales {
    static int[] solve(int[] units, int[][] queries) {
        int[] prefix = new int[units.length + 1];
        for (int i = 0; i < units.length; i++)
            prefix[i + 1] = prefix[i] + units[i];
        int[] result = new int[queries.length];
        for (int q = 0; q < queries.length; q++)
            result[q] = prefix[queries[q][1] + 1] - prefix[queries[q][0]];
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(solve(
            new int[]{120, 340, 560, 410, 220, 90}, new int[][]{{1, 3}, {0, 5}})));
    }
}
