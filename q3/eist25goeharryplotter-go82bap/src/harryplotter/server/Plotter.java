package server;

import model.Canvas;
import model.PlotPoint;
import model.Polynomial;

// DO NOT CHANGE!
class Plotter {
    private static final double GRAPH_SECTION_SLOPE_FLAT = 0.3;
    private static final double GRAPH_SECTION_SLOPE_DIAGONAL = 1.3;
    private static final double GRAPH_SECTION_SLOPE_STEEP = 2.5;

    private final Canvas canvas;

    Plotter(Canvas canvas) {
        this.canvas = canvas;
    }

    /**
     * @param p     The polynomial to plot
     * @param pTick The derivative of the polynomial to plot
     * @return array of plotted points, each with an x, y and m value
     */
    PlotPoint[] calculatePointsToPlot(Polynomial p, Polynomial pTick) {
        int steps = (int) canvas.X_SECTOR() * 1000;
        double stepDistance = (2 * canvas.X_SECTOR()) / steps;
        PlotPoint[] pointsToPlot = new PlotPoint[steps];

        for (int i = 0; i < steps; i++) {
            double x = stepDistance * i - canvas.X_SECTOR();
            double y = PolyCalculations.insertValue(p, x);
            double m = PolyCalculations.insertValue(pTick, x);

            pointsToPlot[i] = new PlotPoint(x * canvas.getXScaling(), y * canvas.getYScaling(), m);
        }
        return pointsToPlot;
    }

    /**
     * @param points Plots a given array of PlotPoints on a canvas and draws x- and y-axis
     * @return The canvas as a single printable String
     */
    String plotPoints(PlotPoint[] points) {
        drawAxis(canvas);

        for (PlotPoint p : points) {
            int xRounded = (int) Math.round(p.x());
            int yRounded = (int) Math.round(p.y());

            char symbolToPlot = getGraphSection(p);

            canvas.placePixelAt(xRounded, yRounded, symbolToPlot);
        }

        String plot = canvas.toString();
        canvas.clearCanvas();
        return plot;
    }

    /**
     * @param p a PlotPoint, of which only the m value (slope) is used to determine which unicode character to use for depiction
     * @return either -, /, ╱, |, ╲ or \, depending on the m value of the given point
     */
    private char getGraphSection(PlotPoint p) {
        char graphSection;
        if (Math.abs(p.m()) < GRAPH_SECTION_SLOPE_FLAT) {
            graphSection = '-';
        } else if (p.m() > 0) {
            if (p.m() < GRAPH_SECTION_SLOPE_DIAGONAL) {
                graphSection = '╱';
            } else if (p.m() < GRAPH_SECTION_SLOPE_STEEP) {
                graphSection = '/';
            } else {
                graphSection = '|';
            }
        } else {
            if (p.m() > -GRAPH_SECTION_SLOPE_DIAGONAL) {
                graphSection = '╲';
            } else if (p.m() > -GRAPH_SECTION_SLOPE_STEEP) {
                graphSection = '\\';
            } else {
                graphSection = '|';
            }
        }
        return graphSection;
    }

    /**
     * @param canvas Canvas to draw the x- and y-axis on
     */
    private void drawAxis(Canvas canvas) {
        canvas.placePixelAt(0, 0, '+');

        canvas.placePixelAt(0, canvas.getLengthY(), '^');
        for (int i = -canvas.getLengthY(); i < canvas.getLengthY(); i++) {
            canvas.placePixelAt(0, i, '|');
        }

        canvas.placePixelAt(canvas.getLengthX(), 0/*canvas.getLengthX() * 2*/, '>');
        for (int i = -canvas.getLengthX(); i < canvas.getLengthX(); i++) {
            canvas.placePixelAt(i, 0, '—');
        }

    }
}
