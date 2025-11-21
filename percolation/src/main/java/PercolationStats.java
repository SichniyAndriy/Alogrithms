import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
import lombok.extern.java.Log;

@Log
public class PercolationStats {
    private static final double CONFIDENCE_95 = 1.96;
    private final double[] thresholds;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException("Wrong input data");
        }
        thresholds = new double[trials];
    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(thresholds);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(thresholds);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        return mean() - (CONFIDENCE_95 * Math.sqrt(stddev()) / Math.sqrt(thresholds.length));
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        return mean() + (CONFIDENCE_95 * Math.sqrt(stddev()) / Math.sqrt(thresholds.length));
    }

    public static void main(String[] args) {
        final int n = Integer.parseInt(args[0]);
        final int t = Integer.parseInt(args[1]);
        PercolationStats percolationStats = new PercolationStats(n, t);
        Percolation percolation;

        int row;
        int col;
        for (int i = 0; i < t; ++i) {
            percolation = new Percolation(n);
            while (!percolation.percolates()) {
                do {
                    row = StdRandom.uniformInt(1, n + 1);
                    col = StdRandom.uniformInt(1, n + 1);
                } while (percolation.isOpen(row, col));
                percolation.open(row, col);
            }
            percolationStats.thresholds[i] = percolation.numberOfOpenSites() / Math.pow(n, 2);
        }
        String result = "\nmean                     = " + percolationStats.mean() +
                        "\nstddev                   = " + percolationStats.stddev() +
                        "\n95%% confidence interval = [" + percolationStats.confidenceLo() +
                                                    ", " + percolationStats.confidenceHi() + "]";
        log.info(result);
    }
}
