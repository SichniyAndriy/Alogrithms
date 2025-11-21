import java.util.Arrays;

public class Successor {
    int[] arr;

    public Successor(int n) {
        arr = new int[n];
        Arrays.parallelPrefix(arr, (a, b) -> a + b + 1);
    }

    public void remove(int x) {
        arr[x] = -1;
    }

    public int findAccessor(int x) {
        return x + (arr[x] == -1 ? 1 : 0);
    }
}
