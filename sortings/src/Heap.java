public class Heap<T> implements Sortable<T> {
    @Override
    public void sort(Comparable<T>[] arr) {

        for (int i = arr.length / 2 - 1; i >= 0; --i) {
            heapify(arr, arr.length, i);
        }

        for (int i = arr.length - 1;  i > 0; --i) {
            swap(arr, i, 0);
            heapify(arr, i, 0);
        }
    }

    private void heapify( Comparable<T>[] arr, int size, int i ) {
        int largest = i;
        int left = i * 2 + 1;
        int right = i * 2 + 2;

        if ( left < size && isLess( arr[largest], arr[left] ) ) {
            largest = left;
        }
        if ( right < size && isLess( arr[largest], arr[right] ) ) {
            largest = right;
        }

        if (largest != i) {
            swap( arr, largest, i );
            heapify( arr, size, largest );
        }
    }
}
