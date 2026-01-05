package client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Component
public class GenericClient {

    private static final Duration TIMEOUT = Duration.ofSeconds(30);
    private final WebClient webClient;

    @Autowired
    public GenericClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public <R> R getRequest(String port, String path, Class<R> responseType) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .port(port)
                        .path(path)
                        .build())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(
                        httpStatus -> httpStatus == BAD_REQUEST,
                        clientResponse -> clientResponse.bodyToMono(BadRequestException.class)
                )
                .bodyToMono(responseType)
                .block(TIMEOUT);
    }

    public <B, R> R postRequest(String port, String path, B body, Class<R> responseType) {
        return webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .port(port)
                        .path(path)
                        .build())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .body(Mono.just(body), body.getClass())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(
                        httpStatus -> httpStatus == BAD_REQUEST,
                        clientResponse -> clientResponse.bodyToMono(BadRequestException.class)
                )
                .bodyToMono(responseType)
                .block(TIMEOUT);
    }
}
