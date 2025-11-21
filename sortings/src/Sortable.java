public interface Sortable<T> {
    void sort(Comparable<T>[] arr);

    default void swap(Comparable<T>[] arr, int p, int q) {
        Comparable<T> tmp = arr[p];
        arr[p] = arr[q];
        arr[q] = tmp;
    }

    default boolean isLess(final Comparable<T> valI, final Comparable<T> valJ) {
        return valI.compareTo((T) valJ) < 0;
    }
}
