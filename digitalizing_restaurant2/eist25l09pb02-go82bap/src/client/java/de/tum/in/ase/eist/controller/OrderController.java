package de.tum.in.ase.eist.controller;

import de.tum.in.ase.eist.model.Order;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public class OrderController {
    private final WebClient webClient;
    private final List<Order> orders;

    public OrderController() {
        this.webClient = WebClient.builder()
            .baseUrl("http://localhost:8080")
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build();
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order.OrderRequest orderRequest, Consumer<List<Order>> ordersConsumer) {
        // TODO Part 2: Make an http post request to the server
    }

    public void updateOrder(UUID orderId, Order.OrderRequest orderRequest, Consumer<List<Order>> ordersConsumer) {
        // TODO Part 2: Make an http put request to the server
    }

    public void deleteOrder(UUID orderId, Consumer<List<Order>> ordersConsumer) {
        // TODO Part 2: Make an http delete request to the server
    }

    public void getAllOrders(Long from, Long to, Consumer<List<Order>> ordersConsumer) {
        // TODO Part 2: Make an https get request to the server
    }
}
