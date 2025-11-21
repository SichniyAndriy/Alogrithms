import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

public class RandomWord {
    public static void main(String[] args) {
        boolean bernoulli;
        String tmp;
        String res = null;
        int i = 0;
        while (!StdIn.isEmpty()) {
            tmp = StdIn.readString();
            bernoulli = StdRandom.bernoulli(1. / ++i);
            if (bernoulli) {
                res = tmp;
            }
        }
        StdOut.println(res);
    }
}
