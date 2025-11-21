import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdRandom;

public class Barnsley {

    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);        // number of points to draw
        StdDraw.setScale(-0.1, 1.1);              // leave a 10% border
        StdDraw.clear(StdDraw.BLACK);   // background color
        StdDraw.setPenColor(0, 255, 0);           // a shade of green

        // starting point
        double x = 0.5;
        double y = 0.0;

        // repeated choose one of four update rules at random
        for (int i = 0; i < n; i++) {
            double tempX;
            double tempY;
            double r = StdRandom.uniformDouble(0.0, 1.0);

            // stem
            if (r <= 0.01)  {
                tempX = 0.50;
                tempY = 0.16 * y;
            }

            // largest left-hand leaflet
            else if (r <= 0.08) {
                tempX = 0.20 * x - 0.26 * y + 0.400;
                tempY =  0.23 * x + 0.22 * y - 0.045;
            }

            // largest right-hand leaflet
            else if (r <= 0.15) {
                tempX = -0.15 * x + 0.28 * y + 0.575;
                tempY =  0.26 * x + 0.24 * y - 0.086;
            }

            // successively smaller leaflets
            else {
                tempX =  0.85 * x + 0.04 * y + 0.075;
                tempY = -0.04 * x + 0.85 * y + 0.180;
            }

            // update (x, y) and draw point
            x = tempX;
            y = tempY;
            StdDraw.point(x, y);
        }
    }

}
