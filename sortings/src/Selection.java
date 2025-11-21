public class Selection<T> implements Sortable<T> {
    public void sort(Comparable<T>[] arr) {
        final int LENGTH = arr.length;
        for (int i = 0; i < LENGTH; ++i) {
            int min = i;
            for (int j = i + 1; j < LENGTH; ++j) {
                if (isLess(arr[j], arr[min])) {
                    min = j;
                }
            }
            swap(arr, i, min);
        }
    }
}
