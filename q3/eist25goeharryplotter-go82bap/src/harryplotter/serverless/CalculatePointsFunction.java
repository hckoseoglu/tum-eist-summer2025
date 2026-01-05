package serverless;

import model.Canvas;
import model.PlotPoint;
import model.Polynomial;
import model.Triple;

/**
 * Serverless function to calculate and return multiple points, given a
 * polynomial f and f', as well as a canvas.
 */
// TODO Task 1: Server to Serverless
public class CalculatePointsFunction</* DON'T CHANGE */ A, B> implements RequestHandler<Triple<Polynomial, Polynomial, Canvas>, PlotPoint[]> {

    @Override
    // TODO change types in this line ↓
    public PlotPoint[] handleRequest(Triple<Polynomial, Polynomial, Canvas> a) {
        var poly1 = a.a();
        var poly2 = a.b();
        var canvas = a.c();

        int steps = (int) canvas.X_SECTOR() * 1000;
        double stepDistance = (2 * canvas.X_SECTOR()) / steps;
        PlotPoint[] pointsToPlot = new PlotPoint[steps];

        for (int i = 0; i < steps; i++) {
            double x = stepDistance * i - canvas.X_SECTOR();
            double y = insertValue(poly1, x);
            double m = insertValue(poly2, x);

            pointsToPlot[i] = new PlotPoint(x * canvas.getXScaling(), y * canvas.getYScaling(), m);
        }
        return pointsToPlot;
    }

    static double insertValue(Polynomial p, double x) {
        double sum = 0;

        for (int i = p.degree(); i >= 0; i--) {
            sum += p.getCoefficientAtIndex(i) * Math.pow(x, i);
        }
        return sum;
    }

}
