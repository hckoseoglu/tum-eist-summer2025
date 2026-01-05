package serverless;

import model.Polynomial;

/**
 * Serverless function to return the derivative Polynomial for a given Polynomial.
 */

// !! Already implemented, no need to change. !!
public class DerivePolynomialFunction<A, B> implements RequestHandler<Polynomial, Polynomial> {
    @Override
    public Polynomial handleRequest(Polynomial p) {
        Polynomial derivedPolynomial = new Polynomial(new double[p.degree()]);

        for (int i = p.degree() - 1; i >= 0; i--) {
            derivedPolynomial.setCoefficientAtIndex(i, (i + 1) * p.getCoefficientAtIndex(i + 1));
        }

        return derivedPolynomial;
    }
}
