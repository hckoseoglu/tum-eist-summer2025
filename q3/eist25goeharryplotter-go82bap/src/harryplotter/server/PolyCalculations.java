package server;

import model.Polynomial;

// DO NOT CHANGE!
class PolyCalculations {
    static Polynomial derive(Polynomial p) {
        Polynomial derivedPolynomial = new Polynomial(new double[p.degree()]);

        for (int i = p.degree() - 1; i >= 0; i--) {
            derivedPolynomial.setCoefficientAtIndex(i, (i + 1) * p.getCoefficientAtIndex(i + 1));
        }

        return derivedPolynomial;
    }

    static double insertValue(Polynomial p, double x) {
        double sum = 0;

        for (int i = p.degree(); i >= 0; i--) {
            sum += p.getCoefficientAtIndex(i) * Math.pow(x, i);
        }
        return sum;
    }

}
