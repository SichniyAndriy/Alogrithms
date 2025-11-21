public class Merge<T> implements Sortable<T> {
    private Comparable<T>[] tmpArr;
    @Override
    public void sort(Comparable<T>[] arr) {
        tmpArr = new Comparable[arr.length];
        sort(arr, 0, arr.length - 1);
    }

    private void sort(Comparable<T>[] arr, int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + (hi - lo) / 2;
        sort(arr, lo, mid);
        sort(arr, mid + 1, hi);
        merge(arr, lo, mid, hi);
    }

    private void merge(Comparable<T>[] arr, int lo, int mid, int hi) {
        int i = lo;
        int j = mid + 1;
        int len = hi - lo + 1;
        System.arraycopy(arr, lo, tmpArr, lo, len);
        for (int k = lo; k <= hi ; ++k) {
            if (i > mid) {
                arr[k] = tmpArr[j++];
            } else if (j > hi) {
                arr[k] = tmpArr[i++];
            } else if (isLess(tmpArr[j], tmpArr[i])) {
                arr[k] = tmpArr[j++];
            } else {
                arr[k] = tmpArr[i++];
            }
        }
    }
}
