import edu.princeton.cs.algs4.In;
import java.util.Arrays;

public class TwoZeroSumFast {
    public static int searchPairs(int[] x) {
        int counter = 0;
        int len = x.length;
        Arrays.sort(x);

        for (int i = 0; i < len; i++) {
            if (Arrays.binarySearch(x, -x[i]) > i) {
                ++counter;
            }
        }
        return counter;
    }

    public static void main(String[] args) {
        In in = new In(args[0]);
        int[] allInts = in.readAllInts();
        long start = System.currentTimeMillis();
        System.out.println(searchPairs(allInts));
        System.out.println(System.currentTimeMillis() - start);
    }
}
