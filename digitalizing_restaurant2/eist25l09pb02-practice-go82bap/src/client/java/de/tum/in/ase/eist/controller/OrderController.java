package de.tum.in.ase.eist.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

import de.tum.in.ase.eist.model.Order;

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
        webClient.post()
                .uri("orders")
                .bodyValue(orderRequest)
                .retrieve()
                .bodyToMono(Order.class)
                .onErrorStop()
                .subscribe(order -> {
                    orders.add(order);
                    ordersConsumer.accept(orders);
                });
    }

    public void updateOrder(UUID orderId, Order.OrderRequest orderRequest, Consumer<List<Order>> ordersConsumer) {
        webClient.put()
                .uri("orders/" + orderId)
                .bodyValue(orderRequest)
                .retrieve()
                .bodyToMono(Order.class)
                .onErrorStop()
                .subscribe(updated -> {
                    for (int i = orders.size() - 1; i >= 0; i--) {
                        if (orders.get(i).getId().equals(updated.getId())) {
                            orders.set(i, updated);
                            break;
                        }
                    }
                    ordersConsumer.accept(orders);
                });
    }

    public void deleteOrder(UUID orderId, Consumer<List<Order>> ordersConsumer) {
        // TODO Part 2: Make an http delete request to the server
        webClient.delete()
                .uri("orders/" + orderId)
                .retrieve()
                .toBodilessEntity()
                .onErrorStop()
                .subscribe(v -> {
                    for (int i = orders.size() - 1; i >= 0; i--) {
                        if (orders.get(i).getId().equals(orderId)) {
                            orders.remove(i);

                        }
                    }
                    ordersConsumer.accept(orders);
                });
    }

    public void getAllOrders(Long from, Long to, Consumer<List<Order>> ordersConsumer) {
        // TODO Part 2: Make an https get request to the server
        webClient.get()
                .uri(uriBuilder -> uriBuilder
                .path("orders")
                .queryParam("from", from)
                .queryParam("to", to)
                .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Order>>() {
                })
                .onErrorStop()
                .subscribe(newOrders -> {
                    orders.clear();
                    orders.addAll(newOrders);
                    ordersConsumer.accept(orders);
                });
    }
}
