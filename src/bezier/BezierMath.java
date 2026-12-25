package bezier;

import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.List;

public final class BezierMath {

    private BezierMath() { }

    public static Point2D deCasteljau(List<Point> points, double t) {
        int n = points.size();
        if (n == 0) {
            throw new IllegalArgumentException("Список опорных точек пуст");
        }

        double[] xs = new double[n];
        double[] ys = new double[n];
        for (int i = 0; i < n; i++) {
            xs[i] = points.get(i).x;
            ys[i] = points.get(i).y;
        }

        for (int r = 1; r < n; r++) {
            for (int i = 0; i < n - r; i++) {
                xs[i] = (1 - t) * xs[i] + t * xs[i + 1];
                ys[i] = (1 - t) * ys[i] + t * ys[i + 1];
            }
        }

        return new Point2D.Double(xs[0], ys[0]);
    }
}