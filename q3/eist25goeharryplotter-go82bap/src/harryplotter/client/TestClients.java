package client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import model.Canvas;
import model.Pair;
import model.PlotPoint;
import model.Polynomial;
import model.Triple;
import server.ServerMain;
import serverless.ServerlessMain;

@Component
public class TestClients {

    private static final String READ_URL = "/read";
    private static final String DERIVE_URL = "/derive";
    private static final String CALC_URL = "/calc";
    private static final String PLOT_URL = "/plot";
    private static final String FACADE_URL = "/harryplotter";

    private static final int SIZE = 20;

    private final GenericClient polyClient;
    private double[] coefficients;

    private String port;

    @Autowired
    public TestClients(GenericClient polyClient) {
        this.polyClient = polyClient;
        while (true) {
            //testServer();                   //TODO Task 2: Facade Pattern - change to the function you want to test
            testNoFacadeServerless();
            //testFacadeServerless();
        }
    }

    private void testServer() {
        port = ServerMain.port;
        coefficients = IO.readCoefficients();

        Polynomial poly = polyClient.postRequest(port, READ_URL, coefficients, Polynomial.class);
        Polynomial derive = polyClient.postRequest(port, DERIVE_URL, poly, Polynomial.class);
        PlotPoint[] points = polyClient.postRequest(port, CALC_URL, new Polynomial[]{poly, derive}, PlotPoint[].class);
        String plot = polyClient.postRequest(port, PLOT_URL, points, String.class);

        assert coefficients != null;
        IO.drawPlot(plot, coefficients);
    }

    private void testNoFacadeServerless() {
        port = ServerlessMain.port;
        coefficients = IO.readCoefficients();

        Canvas canvas = new Canvas(SIZE, SIZE);

        Polynomial poly = polyClient.postRequest(port, READ_URL, coefficients, Polynomial.class);
        Polynomial derive = polyClient.postRequest(port, DERIVE_URL, poly, Polynomial.class);
        PlotPoint[] points = polyClient.postRequest(port, CALC_URL, new Triple<>(poly, derive, canvas), PlotPoint[].class);
        String plot = polyClient.postRequest(port, PLOT_URL, new Pair<>(points, canvas), String.class);

        assert coefficients != null;
        IO.drawPlot(plot, coefficients);
    }

    private void testFacadeServerless() {
        port = ServerlessMain.port;
        coefficients = IO.readCoefficients();

        String plot = polyClient.postRequest(port, FACADE_URL, new Triple<>(SIZE, SIZE, coefficients), String.class);

        assert coefficients != null;
        IO.drawPlot(plot, coefficients);
    }
}
