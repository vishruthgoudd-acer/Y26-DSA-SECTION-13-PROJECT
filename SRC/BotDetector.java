
public class BotDetector {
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
    }

    public static void main(String[] args) {
        System.out.println(detect(new int[]{7, 3, 7, 9, 7, 3, 11, 7}));
    }
}
