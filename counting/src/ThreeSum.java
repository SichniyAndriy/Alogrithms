import edu.princeton.cs.algs4.In;

public class ThreeSum {
    public static int countThree(int[] x) {
        int counter = 0;
        int len = x.length;
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                for (int k = j + 1; k < len; k++) {
                    if ((x[i] + x[j] + x[k]) == 0) {
                        counter++;
                    }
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
            System.out.printf("%8d Time for file %s: %10.2f seconds\n", count, str, duration / 1000.);
        }
    }
}
