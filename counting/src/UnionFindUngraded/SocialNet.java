import java.time.LocalDateTime;
import java.util.Arrays;

public class SocialNet {
    private final int[] id;
    private final int[] sizes;
    private int amountComponents;
    private LocalDateTime timeOfLastUnion;

    public SocialNet(int n) {
        id = new int[n];
        Arrays.parallelPrefix(id, (a, b) -> a + b + 1);
        sizes = new int[n];
        Arrays.fill(sizes , 1);
        amountComponents = n;
    }

    public LocalDateTime getTimeOfLastUnion() {
        return timeOfLastUnion;
    }
    public boolean isConnected(int p, int q) {
        return findRoot(p) == findRoot(q);
    }

    public int findRoot(int i) {
        while (id[i] != i) {
            i = id[i];
        }
        return i;
    }

    public boolean union(int p, int q, LocalDateTime timeUnion) {
        int rootP = findRoot(p);
        int rootQ = findRoot(q);
        if (rootP == rootQ) {
            return false;
        }

        if (sizes[rootP] < sizes[rootQ]) {
            id[rootP] = rootQ;
            sizes[rootQ] += sizes[rootQ];
        } else {
            id[rootQ] = rootP;
            sizes[rootP] += sizes[rootQ];
        }
        --amountComponents;
        if (amountComponents == 1) {
            timeOfLastUnion = timeUnion;
        }
        return true;
    }
}
