package client;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

@Configuration
class ClientConfig {
    private static final int CONNECTION_TIMEOUT = 30;

    @Bean
    public WebClient webClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder
                .exchangeStrategies(ExchangeStrategies.builder()
                        .codecs(configurer -> configurer
                                .defaultCodecs()
                                .maxInMemorySize(1024 * 1024))
                        .build())
                .baseUrl("http://localhost:")
                .clientConnector(new ReactorClientHttpConnector(createHttpClient()))
                .build();
    }

    private static HttpClient createHttpClient() {
        return HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, CONNECTION_TIMEOUT * 1000)
                .option(ChannelOption.SO_KEEPALIVE, false)
                .doOnConnected(connection -> connection
                        .addHandlerLast(new ReadTimeoutHandler(CONNECTION_TIMEOUT))
                        .addHandlerLast(new WriteTimeoutHandler(CONNECTION_TIMEOUT))
                );
    }
}
