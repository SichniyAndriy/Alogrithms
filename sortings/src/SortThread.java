import java.util.Arrays;
import java.util.concurrent.Callable;

public class SortThread<T> implements Callable<String> {
    Sortable<T> type;
    Comparable<T>[] arr;

    public SortThread(Sortable<T> type, Comparable<T>[] arr) {
        this.type = type;
        this.arr = arr;
    }

    @Override
    public String call() throws Exception {
        String name = type.getClass().getName();
        long start = System.currentTimeMillis();
        type.sort(Arrays.copyOf(arr, arr.length));
        double res = (System.currentTimeMillis() - start) / 1000.;
        return String.format("%n%-10s : %f seconds", name, res);
    }
}
