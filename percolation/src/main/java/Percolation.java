public class Percolation {
    private final int line;
    private final int[] landscape;
    private final int[] sizes;
    private int numberOfOpenSites;

    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Wrong constructor's argument");
        }
        line = n + 2;
        int size = (int) Math.pow(line, 2);
        landscape = new int[size];
        sizes = new int[size];
        for (int i = 0; i < size; i++) {
            landscape[i] = -1;
            sizes[i] = 0;
        }
        numberOfOpenSites = 0;
    }

    public void open(int row, int col) {
        if (isOpen(row, col)) {
            return;
        }

        int i = row * line + col;
        landscape[i] = i;
        sizes[i] = 1;
        ++numberOfOpenSites;
        if (col > 1 && isOpen(row, col - 1)) { // isOpenLeft
            union(i, row * line + (col - 1));
        }
        if (row > 1 && isOpen(row - 1, col)) { // isOpenUp
            union(i, (row - 1) * line + col);
        }
        if (col < line - 2 && isOpen(row, col + 1)) { // isOpenWright
            union(i, row * line + (col + 1));
        }
        if (row < line - 2 && isOpen(row + 1, col)) { // isOpenDown
            union(i, (row + 1) * line + col);
        }
    }

    public boolean isOpen(int row, int col) {
        checkArg(row);
        checkArg(col);
        if (row < 1 || col < 1 || row > line || col > line) {
            return false;
        }
        return landscape[row * line + col] > -1;
    }

    public boolean isFull(int row, int col) {
        checkArg(row);
        checkArg(col);
        if (!isOpen(row, col)) {
            return false;
        }
        int p = row * line + col;
        for (int i = 1; i < line - 1; ++i) {
            if (!isOpen(1, i)) {
                continue;
            }
            if (connected(p,line + i)) {
                return true;
            }
        }
        return false;
    }

    public int numberOfOpenSites() {
        return numberOfOpenSites;
    }

    public boolean percolates() {
        for (int i = 1; i < line - 1; ++i) {
            if (isFull(line - 2, i)) {
                return true;
            }
        }
        return false;
    }

    private void union(int p, int q) {
        int rootP = find(p);
        int rootQ = find(q);
        if (rootP == rootQ) {
            return;
        }
        if (sizes[rootP] < sizes[rootQ]) {
            landscape[rootP] = rootQ;
            sizes[rootQ] += sizes[rootP];
        } else {
            landscape[rootQ] = rootP;
            sizes[rootP] += sizes[rootQ];
        }
    }

    private boolean connected(int p, int q) {
        return find(p) == find(q);
    }

    private int find(int i) {
        while (i != landscape[i]) {
            i = landscape[i];
        }
        return i;
    }

    private void checkArg(int i) {
        if (i <= 0 || i > line - 2) {
            throw new IllegalArgumentException("Wrong argument");
        }
    }

    public static void main(String[] args) {
    }

//    public void printLandscape() {
//        System.out.print("\n   | ");
//        for (int i = 1; i < line - 1; ++i) {
//            System.out.printf(" %3d ", i);
//        }
//        System.out.print("\n   | ");
//        for (int i = 1; i < line - 1; ++i) {
//            System.out.print(" ___ ");
//        }
//        System.out.println();
//        for (int i = 1; i < line - 1; ++i) {
//            System.out.printf(" %3d |", i);
//            for (int j = 1; j < line - 1; ++j) {
//                System.out.printf(" %3d ", landscape[i * line + j]);
//            }
//            System.out.println();
//        }
//        System.out.println("\n");
//    }
}
