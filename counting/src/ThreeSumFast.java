package src.UnionFindUngraded;

import edu.princeton.cs.algs4.In;
import java.util.Arrays;

public class ThreeSumFast {
    private static int countThree(int[] x) {
        int counter = 0;
        int len = x.length;

        Arrays.sort(x);
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                if (Arrays.binarySearch(x, -x[i] - x[j]) > j) {
                    counter++;
                }
            }
        }
        return counter;
    }

    public static void main(String[] args) {
        for (String str: args) {
            In in = new In(str);
            int[] allInts = in.readAllInts();
            long start = System.currentTimeMillis();
            int count = countThree(allInts);
            long duration = System.currentTimeMillis() - start;
            System.out.printf("%8d Time for file %12s: %10.2f seconds\n", count, str, duration / 1000.);
        }
    }
}
