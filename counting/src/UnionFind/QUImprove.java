import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class QUImprove {
    public static void main(String[] args) throws IOException {
        WQU weightedQU;
        try (FileReader fileReader = new FileReader(args[0]);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String read = bufferedReader.readLine();
            int len = Integer.parseInt(read);
            weightedQU = new WQU(len);
            weightedQU.showId();
            weightedQU.showSizes();
            int x, y;
            while (bufferedReader.ready()) {
                String[] line = bufferedReader.readLine().split(" ");
                x = Integer.parseInt(line[0]);
                y = Integer.parseInt(line[1]);
                doUnion(weightedQU, x, y);
            }
        }

        weightedQU.showId();
        weightedQU.showSizes();

//        doUnion(weightedQU, 3,4);
//        weightedQU.showId();
//        weightedQU.showSizes();
//
//        doUnion(weightedQU, 3,8);
//        weightedQU.showId();
//        weightedQU.showSizes();
//
//        doUnion(weightedQU, 8,9);
//        weightedQU.showId();
//        weightedQU.showSizes();
//
//
//        doUnion(weightedQU, 5,6);
//        weightedQU.showId();
//        weightedQU.showSizes();
//
//        doUnion(weightedQU, 6,4);
//        weightedQU.showId();
//        weightedQU.showSizes();
    }

    private static void doUnion(final WQU weightedQU, final int x, final int y) {
        String TEMPLATE = "isConnected %d and %d: %b\n";
        //System.out.printf(TEMPLATE, x, y, weightedQU.isConnected(x, y));
        System.out.printf("Union %d and %d %b\n", x, y, weightedQU.union(x, y));
        //System.out.printf(TEMPLATE, x, y, weightedQU.isConnected(x, x));
    }

    private static class WQU {
        private final String STR;
        private final int[] id;
        private final int[] sizes;
        private int componentsAmount;

        private WQU(final int len) {
            id = new int[len];
            Arrays.parallelPrefix(id, (a, b) -> a + b + 1);
            sizes = new int[len];
            Arrays.fill(sizes, 1);
            componentsAmount = len;
            STR = "Indexes: " + Arrays.toString(id);
        }

        public void showId() {
            System.out.println(STR);
            System.out.println("Values:  " + Arrays.toString(id) + " - "+ componentsAmount + " components");
            System.out.println();
        }

        public void showSizes() {
            System.out.println(STR);
            System.out.println("Amounts: " + Arrays.toString(sizes));
            System.out.println();
        }

        public boolean union(final int p, final int q) {
            int rootP = findRoot(p);
            int rootQ = findRoot(q);
            if (rootP == rootQ) {
                return false;
            }
            if (sizes[rootP] < sizes[rootQ]) {
                id[rootP] = rootQ;
                sizes[rootQ] += sizes[rootP];
            } else {
                id[rootQ] = rootP;
                sizes[rootP] += sizes[rootQ];
            }
            --componentsAmount;
            return true;
        }

        public boolean isConnected(final int p, final int q) {
            return findRoot(p) == findRoot(q);
        }

        private int findRoot(int i) {
            while (i != id[i]) {
                i = id[i];
            }
            return i;
        }
    }
}
