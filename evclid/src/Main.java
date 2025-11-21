public class Main {
    public static void main(String[] args) {
        System.out.println(evclidAlgorithm(Integer.parseInt(args[0]), Integer.parseInt(args[1])));
        //System.out.println(evclidAlgorithm(1800, 563));
    }

    public static int evclidAlgorithm(int p, int q) {
        return (q == 0) ? p : evclidAlgorithm(q, p % q);
    }
}
