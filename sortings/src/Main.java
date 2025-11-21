import java.util.Random;

public class Main {
    private static final Random RANDOM = new Random();
    private static final int LENGTH = 200_000;
    private static final int LOW_BOUND = -LENGTH * 10 - 1;
    private static final int HIGH_BOUND = LENGTH * 10;

    public static void main(String[] args) {
        Integer[] arr = new Integer[LENGTH];
        for (int i = 0; i < LENGTH; i++) {
            arr[i] = RANDOM.nextInt(LOW_BOUND, HIGH_BOUND);
        }
        makeComparing(arr);
    }

    public static void makeComparing(Integer[] arr) {
        Selection<Integer> selection = new Selection<>();
        Insertion<Integer> insertion = new Insertion<>();
        Merge<Integer> merge = new Merge<>();
        Shell<Integer> shell = new Shell<>();
        Heap<Integer> heap = new Heap<>();
        Quick<Integer> quick = new Quick<>();

        SortCompare sortCompare = new SortCompare();
        long start = System.currentTimeMillis();
        String comparing = sortCompare.compare(arr, selection, insertion, merge, shell, heap, quick);
        long end = System.currentTimeMillis();
        double res = (end - start) / 1000.;
        String resString = "\n Всього часу роботи програми: " + res + " c.";
        System.out.println("\nSorting array in " + formatNumber() + " elements: " + comparing + resString);
    }

//    private static void testSorting(Integer[] arr, Sortable<Integer> sorting) {
//        showArr(arr, sorting);
//        sorting.sort(arr);
//        showArr(arr, sorting);
//    }
//
//    public static void showArr(Integer[] arr, Sortable<Integer> sorting) {
//        System.out.println(sorting.getClass().getName() + ": " + Arrays.toString(arr));

//    }

    private static String formatNumber() {
        String str = String.valueOf(Main.LENGTH);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = str.length() - 1, j = 1; i >= 0; --i, ++j) {
            stringBuilder.insert(0, str.charAt(i));
            if (j % 3 == 0 && i != 0) {
                stringBuilder.insert(0, " ");
            }
        }
        return stringBuilder.toString();
    }
}
