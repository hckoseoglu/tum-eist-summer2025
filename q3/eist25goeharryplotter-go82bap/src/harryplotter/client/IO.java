package client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class IO {

    public static double[] readCoefficients() {
        System.out.println("""
                Welcome to the polynomial plotter!
                Please enter coefficients for the polynomial in a way of '... + ax² + bx + c'
                For example: input: 0.4 0 2 -1 is interpreted as 0.4x³ + 0x² + 2x - 1""");
        Scanner scanner = new Scanner(System.in);
        List<Double> coefficients = new ArrayList<>();

        for (String s : scanner.nextLine().split(" ")) {
            try {
                coefficients.add(Double.parseDouble(s));
            } catch (NumberFormatException ignored) {
                System.out.println("Invalid coefficient value: " + s + " will be replaced with 0");
                coefficients.add(0d);
            }
        }

        Collections.reverse(coefficients);
        return coefficients.stream().mapToDouble(Double::doubleValue).toArray();
    }

    public static void drawPlot(String plot, double... coefficients) {
        StringBuilder builder = new StringBuilder();
        for (int i = coefficients.length - 1; i > 0; i--) {
            builder.append(coefficients[i])
                    .append("x^")
                    .append(i)
                    .append(" + ");
        }

        builder.append(coefficients[0]);

        System.out.println("The plot of the polynomial f(x) = " + builder + " is:\n" + plot);
    }
}
