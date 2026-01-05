package serverless;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import model.Canvas;
import model.Pair;
import model.PlotPoint;
import model.Polynomial;
import model.Triple;

public class RouteMapper implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {
    private final ObjectMapper objectMapper;

    private final DerivePolynomialFunction<Object, Object> derivePolynomialFunction;
    private final ReadPolynomialFunction<Object, Object> readPolynomialFunction;
    private final CalculatePointsFunction<Object, Object> calculatePointsFunction;
    private final PlotPointsFunction<Object, Object> plotPointsFunction;

    public RouteMapper() {
        objectMapper = new ObjectMapper();
        derivePolynomialFunction = new DerivePolynomialFunction<>();
        readPolynomialFunction = new ReadPolynomialFunction<>();
        calculatePointsFunction = new CalculatePointsFunction<>();
        plotPointsFunction = new PlotPointsFunction<>();
    }


    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent event) {
        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();
        switch (event.getPath()) {
            case "/test":
                System.out.println("Endpoint test SUCCESS");
                break;
            case "/read":
                try {
                    var parameter = objectMapper.readValue(event.getBody(), double[].class);
                    Polynomial p = readPolynomialFunction.handleRequest(parameter);
                    response.setBody(objectMapper.writeValueAsString(p));
                    response.setStatusCode(200);
                } catch (Exception e) {
                    response.setStatusCode(500);
                    response.setBody("Error occurred: " + e.getMessage());
                }
                break;
            case "/derive":
                try {
                    var parameter = objectMapper.readValue(event.getBody(), Polynomial.class);
                    var p = derivePolynomialFunction.handleRequest(parameter);
                    response.setBody(objectMapper.writeValueAsString(p));
                    response.setStatusCode(200);
                } catch (Exception e) {
                    response.setStatusCode(500);
                    response.setBody("Error occurred: " + e.getMessage());
                }
                break;
            case "/calc":
                try {
                    var parametersWrap = objectMapper.readValue(event.getBody(), new TypeReference<Triple<Polynomial, Polynomial, Canvas>>() {});
                    PlotPoint[] calculatedPoints = calculatePointsFunction.handleRequest(parametersWrap);        // TODO Task 1: Server to Serverless
                    response.setBody(objectMapper.writeValueAsString(calculatedPoints));
                    response.setStatusCode(200);
                } catch (Exception e) {
                    response.setStatusCode(500);
                    response.setBody("Error occurred: " + e.getMessage());
                }
                break;
            case "/plot":
                try {
                    var parametersWrap = objectMapper.readValue(event.getBody(), new TypeReference<Pair<PlotPoint[], Canvas>>() {});
                    String plotAsString = plotPointsFunction.handleRequest(parametersWrap); // TODO Task 1: Server to Serverless
                    response.setBody(objectMapper.writeValueAsString(plotAsString));
                    response.setStatusCode(200);
                } catch (Exception e) {
                    response.setStatusCode(500);
                    response.setBody("Error occurred: " + e.getMessage());
                }
                break;
            case "/harryplotter":
                try {
                    Triple<Integer, Integer, double[]> parametersWrap = objectMapper.readValue(event.getBody(), new TypeReference<>() {});
                    HarryPlotterFacade hpf = new HarryPlotterFacade(parametersWrap.a(), parametersWrap.b());
                    String plotAsString = hpf.handleRequest(parametersWrap.c());
                    response.setBody(plotAsString);
                    response.setStatusCode(200);
                } catch (Exception e) {
                    response.setStatusCode(500);
                    response.setBody("Error occurred: " + e.getMessage());
                }
                break;
        }
        return response;
    }
}
