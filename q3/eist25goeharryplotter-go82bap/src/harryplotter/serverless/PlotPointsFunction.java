package serverless;

import model.Canvas;
import model.Pair;
import model.PlotPoint;

/**
 * Serverless function to plot given points and return the plot as a string.
 */
// TODO Task 1: Server to Serverless
public class PlotPointsFunction</* DON'T CHANGE */ A, B> implements RequestHandler<Pair<PlotPoint[], Canvas>, String> {

    private static final double GRAPH_SECTION_SLOPE_FLAT = 0.3;
    private static final double GRAPH_SECTION_SLOPE_DIAGONAL = 1.3;
    private static final double GRAPH_SECTION_SLOPE_STEEP = 2.5;

    @Override
    // TODO change types in this line ↓
    public String handleRequest(Pair<PlotPoint[], Canvas> a) {
        var points = a.a();
        var canvas = a.b();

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
