import java.util.Arrays;

public class UFCanonicalEl {
    int[] id;
    int[] sizes;
    int[] maxValues;
    int amountComponents;

    public UFCanonicalEl(int n) {
        id = new int[n];
        Arrays.parallelPrefix(id, (a, b) -> a + b + 1);
        maxValues = new int[n];
        Arrays.parallelPrefix(maxValues, (a, b) -> a + b + 1);
        sizes = new int[n];
        Arrays.fill(sizes, 1);
        amountComponents = n;
    }

    private int findRoot(int i) {
        while (id[i] != i) {
            i = id[i];
        }
        return i;
    }

    public int findMaxInComponent(int i) {
        int rootI = findRoot(i);
        return maxValues[rootI];
    }

    private boolean isConnected(int p, int q) {
        return findRoot(p) == findRoot(q);
    }

    private boolean union(int p, int q) {
        int rootP = findRoot(p);
        int rootQ = findRoot(q);
        if (rootP == rootQ) {
            return false;
        }
        if (sizes[rootP] < sizes[rootQ]) {
            id[rootP] = rootQ;
            sizes[rootQ] += sizes[rootP];
            if (maxValues[rootQ] < maxValues[rootP]) {
                maxValues[rootQ] = maxValues[rootP];
            }
        } else {
            id[rootQ] = rootP;
            sizes[rootP] += sizes[rootQ];
            if (maxValues[rootP] < maxValues[rootQ]) {
                maxValues[rootP] = maxValues[rootQ];
            }
        }
        --amountComponents;
        return true;
    }
}
