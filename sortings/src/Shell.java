public class Shell<T> implements Sortable<T> {
    @Override
    public void sort(Comparable<T>[] arr) {
       final int LENGTH = arr.length;
       int step = 1;
       while (step <= LENGTH) {
           step *= step * 3 + 1;
       }
        while (step > 0) {
           for (int i = step; i < LENGTH; i++) {
               for(int j = i; j >= step && isLess(arr[j], arr[j - step]); j -= step) {
                   swap(arr, j, j - step);
               }
           }
           step /= 3;
       }
    }
}
