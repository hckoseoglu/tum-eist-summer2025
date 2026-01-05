package model;

public record Polynomial(double... coefficients){

    public double getCoefficientAtIndex(int index) {
        if (index < 0 || index >= coefficients.length) {
            throw new IndexOutOfBoundsException("Index is either negative or the polynomial's degree is less than the index.");
        }
        return coefficients[index];
    }

    /**
     * In case the given index is greater than the polynomial's degree, the coefficient array is extended to allow for a coefficient at the given index.
     */
    public void setCoefficientAtIndex(int index, double newCoefficient) {
        if (index < 0 || index >= coefficients.length) {
            throw new IndexOutOfBoundsException("Index is negative.");
        }

        coefficients[index] = newCoefficient;
    }

    public int degree() {
        return coefficients.length - 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = degree(); i > 1; i--) {
            sb.append(getCoefficientAtIndex(i)).append("x^").append(i).append(" + ");
        }

        if (degree() > 0) {
            sb.append(getCoefficientAtIndex(1)).append("x + ");
        }

        sb.append(getCoefficientAtIndex(0));
        return sb.toString();
    }
}
