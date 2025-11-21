import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class SortCompare {
    @SafeVarargs
    public final <T> String compare(Comparable<T>[] arr, Sortable<T>... types) {
        StringBuilder stringBuilder = new StringBuilder();
        ExecutorService executorService = Executors.newWorkStealingPool();
        List<Future<String>> futures = new ArrayList<>();

        for (Sortable<T> type: types) {
            futures.add(executorService.submit(new SortThread<>(type, arr)));
        }
        executorService.shutdown();

        for (Future<String> future: futures) {
            try {
                stringBuilder.append(future.get());
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException("Exception: ", e);
            }
        }
        return stringBuilder.toString();
    }
}
