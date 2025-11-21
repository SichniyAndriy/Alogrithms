package anagram;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class AnagramApp {
    private static int count;

    public static void main( String[] args ) throws IOException {
        System.out.print("Введіть слово: ");
        String stringFromConsole = getStringFromConsole();
        char[] arr = stringFromConsole.toCharArray();
        count = 0;
        doAnagrams( arr, arr.length );
    }

    public static void doAnagrams( char[] arr, int size ) {
        if ( size == 1 ) {
            System.out.printf( "%5d: %s%n",  ++count, Arrays.toString( arr ) );;
        }
        for ( int i = 0; i < size; ++i ) {
            doAnagrams( arr, size - 1 );
            rotate( arr, size );
        }
    }

    private static void rotate( char[] arr, int size ) {
        int position = arr.length - size;
        char temp = arr[ position ];
        int i;
        for ( i = position + 1; i < arr.length ; ++i ) {
            arr[ i - 1 ] = arr[ i ];
        }
        arr[ i - 1 ] = temp;
    }

    static String getStringFromConsole() throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader( System.in );
        BufferedReader bufferedReader = new BufferedReader( inputStreamReader );
        return bufferedReader.readLine();
    }
}
