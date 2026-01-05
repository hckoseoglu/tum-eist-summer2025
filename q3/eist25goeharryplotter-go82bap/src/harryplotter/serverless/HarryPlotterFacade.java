package serverless;

import model.Canvas;
import model.Pair;
import model.PlotPoint;
import model.Polynomial;
import model.Triple;

/**
 * Serverless function to return the derivative Polynomial for a given
 * Polynomial.
 */
// TODO Task 2: Facade Pattern
@SuppressWarnings("rawtypes")
public class HarryPlotterFacade implements RequestHandler<double[], String> {

    private ReadPolynomialFunction readPolynomialFunction;
    private DerivePolynomialFunction derivePolynomialFunction;
    private CalculatePointsFunction calculatePointsFunction;
    private PlotPointsFunction plotPointsFunction;

    private final Canvas canvas;

    public HarryPlotterFacade(int lengthX, int lengthY) {
        canvas = new Canvas(lengthX, lengthY);
        derivePolynomialFunction = new DerivePolynomialFunction<>();
        readPolynomialFunction = new ReadPolynomialFunction<>();
        calculatePointsFunction = new CalculatePointsFunction<>();
        plotPointsFunction = new PlotPointsFunction<>();
    }

    @Override
    public String handleRequest(double... doubles) {
        Polynomial p = readPolynomialFunction.handleRequest(doubles);
        var x = derivePolynomialFunction.handleRequest(p);
        Triple<Polynomial, Polynomial, Canvas> triple = new Triple<>(p, x, canvas);
        PlotPoint[] calculatedPoints = calculatePointsFunction.handleRequest(triple);
        String res = plotPointsFunction.handleRequest(new Pair<>(calculatedPoints, canvas));
        return res;
    }
}
