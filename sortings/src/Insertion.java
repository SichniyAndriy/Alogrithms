public class Insertion<T> implements Sortable<T> {
    public void sort( Comparable<T>[] arr ) {
        final int LENGTH = arr.length;
        for ( int i = 1; i < LENGTH; i++ ) {
            for ( int j = i; j > 0 && isLess( arr[ j ], arr[ j - 1 ] ); --j ) {
                swap( arr, j, j - 1 );
            }
        }
    }
}
