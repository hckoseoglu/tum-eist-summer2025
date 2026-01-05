package serverless;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// DO NOT CHANGE!
@RestController
public class Serverless {
    private final RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> requestHandler;

    public Serverless() {
        requestHandler = new RouteMapper();
    }

    @PostMapping({"/read", "/derive", "/calc", "/plot", "/harryplotter"})
    public ResponseEntity<Object> serveRequests(HttpServletRequest request, @RequestBody String body) {
        System.out.println("Call to endpoint '" + request.getRequestURI() + "' on serverless");
        APIGatewayProxyRequestEvent requestEvent = springToAws(request, body);
        APIGatewayProxyResponseEvent responseEvent = requestHandler.handleRequest(requestEvent);
        return ResponseEntity.status(responseEvent.getStatusCode()).body(responseEvent.getBody());
    }

    private APIGatewayProxyRequestEvent springToAws(HttpServletRequest request, String body) {
        String httpMethod = request.getMethod();
        String requestPath = request.getRequestURI();

        return new APIGatewayProxyRequestEvent()
                .withHttpMethod(httpMethod)
                .withPath(requestPath)
                .withBody(body);
    }

}
