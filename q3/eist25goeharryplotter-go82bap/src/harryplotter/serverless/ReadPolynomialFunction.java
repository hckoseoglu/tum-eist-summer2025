package serverless;

import model.Polynomial;

/**
 * Serverless function to turn a given array of coefficients into a Polynomial object.
 */

// !! Already implemented, no need to change. !!
public class ReadPolynomialFunction<A, B> implements RequestHandler<double[], Polynomial> {
    @Override
    public Polynomial handleRequest(double[] p) {
        return new Polynomial(p);
    }
}
