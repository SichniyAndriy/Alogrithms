public class Quick<T> implements Sortable<T> {
    @Override
    public void sort(Comparable<T>[] arr) {
        sort(arr, 0, arr.length - 1);
    }

    private void sort(Comparable<T>[] arr, int from, int to) {
        if (from >= to) {
            return;
        }
        int i = from;
        int j = to;
        Comparable<T> pivot = arr[from + (to - from) / 2];
        while (i <= j) {
            while (isLess(arr[i], pivot)) {
                ++i;
            }
            while (isLess(pivot, arr[j])) {
                --j;
            }
            if (i < j) {
                swap(arr, i++, j--);
            } else if (i == j){
                ++i;
                --j;
            }
        }
        sort(arr, from, i - 1);
        sort(arr, i, to);
    }
}
