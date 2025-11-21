import java.util.Arrays;

public class QFBase {
    public static void main(String[] args) {
        QF qF = new QF();
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        qF.union(0, 1);
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        qF.union(1, 6);
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        qF.union(2, 7);
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        qF.union(7, 8);
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        qF.union(1, 2);
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        qF.union(0, 5);
        System.out.println("\n" + Arrays.toString(qF.arrInt) + "\n");
        System.out.println("Is connected 5 and 7: " + qF.isConnected(5, 7));
    }

    private static class QF {
        private final int[] arrInt;
        private final int LEN = 10;

        private QF() {
            this.arrInt = new int[LEN];
            Arrays.parallelPrefix(this.arrInt, (a, b) -> a + b + 1);
        }

        public boolean isConnected(final int p, final int q) {
            return arrInt[p] == arrInt[q];
        }

        public void union(final int p, final int q) {
            if (p > LEN || q > LEN) {
                System.out.println("Array out of bounds");
                return;
            }
            final int a = arrInt[p];
            final int b = arrInt[q];
            for (int i = 0; i < LEN; i++) {
                if (arrInt[i] == a) {
                    arrInt[i] = b;
                }
            }
        }
    }
}
