package server;

import model.Canvas;
import model.PlotPoint;
import model.Polynomial;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Server {
    private final Plotter plotter;
    private static final int lengthX = 20;
    private static final int lengthY = 20;

    public Server() {
        plotter = new Plotter(new Canvas(lengthX, lengthY));
    }

    @GetMapping("/test")
    public ResponseEntity<Polynomial> test() {
        System.out.println("Call to endpoint '/test' on server");
        double[] coefficients = {3.0, 2.0, 1.0};
        Polynomial poly = new Polynomial(coefficients);
        return ResponseEntity.ok(poly);
    }

    @PostMapping("/read")
    public ResponseEntity<Polynomial> readPolynomial(@RequestBody double... coefficients) {
        System.out.println("Call to endpoint '/read' on server");
        Polynomial poly = new Polynomial(coefficients);
        return ResponseEntity.ok(poly);
    }

    @PostMapping("/derive")
    public ResponseEntity<Polynomial> derivePolynomial(@RequestBody Polynomial polynomial) {
        System.out.println("Call to endpoint '/derive' on server");
        return ResponseEntity.ok(PolyCalculations.derive(polynomial));
    }

    @PostMapping("/calc")
    public ResponseEntity<PlotPoint[]> calculatePoints(@RequestBody Polynomial[] polynomials) {
        System.out.println("Call to endpoint '/calc' on server");
        return ResponseEntity.ok(plotter.calculatePointsToPlot(polynomials[0], polynomials[1]));
    }

    @PostMapping("/plot")
    public ResponseEntity<String> plotPolynomial(@RequestBody PlotPoint[] points) {
        System.out.println("Call to endpoint '/plot' on server");
        return ResponseEntity.ok(plotter.plotPoints(points));
    }

}
