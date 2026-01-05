package de.tum.in.ase.eist.rest;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import de.tum.in.ase.eist.model.Customer;
import de.tum.in.ase.eist.model.Order;
import de.tum.in.ase.eist.model.Order.MenuItem;
import de.tum.in.ase.eist.service.CustomerService;
import de.tum.in.ase.eist.service.OrderService;
import de.tum.in.ase.eist.util.CustomerSortingOptions;

@RestController
@RequestMapping(consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
public class OrderResource {

    private final OrderService orderService;
    private final CustomerService customerService;

    public OrderResource(OrderService orderService, CustomerService customerService) {
        this.orderService = orderService;
        this.customerService = customerService;
    }

    // TODO Part 1: Implement the specified endpoints here
    @GetMapping("orders")
    public ResponseEntity<List<Order>> getAllOrders(@RequestParam(value = "from", defaultValue = "") Long from, @RequestParam(value = "to", defaultValue = "") Long to) {
        var alloOrders = orderService.getAllOrders(to, from);
        return ResponseEntity.ok(alloOrders);
    }

    @PostMapping("orders")
    public ResponseEntity<Order> createOrder(@RequestBody Order.OrderRequest orderRequest) {
        var allCustomers = customerService.getAllPersons(new CustomerSortingOptions());
        boolean exists = false;
        for (Customer c : allCustomers) {
            if (c.getId().equals(orderRequest.getCustomerId())) {
                exists = true;
            }
        }
        if (!exists) {
            return ResponseEntity.badRequest().build();
        }

        String item = orderRequest.getItem();

        boolean valid = false;
        for (MenuItem m : Order.MenuItem.values()) {
            if (m.name().equalsIgnoreCase(item)) {
                valid = true;
            }
        }
        if (!valid) {
            return ResponseEntity.badRequest().build();
        }
        Order order = new Order();
        order.setItem(MenuItem.valueOf(orderRequest.getItem()));
        order.setCustomerId(orderRequest.getCustomerId());
        order.setOrderedOn(LocalDate.now());
        var returned = orderService.saveOrder(order);
        return ResponseEntity.ok(returned);
    }

    @PutMapping("orders/{orderId}")
    public ResponseEntity<Order> updateOrder(@RequestBody Order.OrderRequest orderRequest, @PathVariable("orderId") UUID orderId) {

        var allOrders = orderService.getAllOrders(null, null);
        boolean orderExists = false;
        for (Order order : allOrders) {
            if (order.getId().equals(orderId)) {
                orderExists = true;
            }
        }

        if (!orderExists) {
            return ResponseEntity.badRequest().build();
        }

        var allCustomers = customerService.getAllPersons(new CustomerSortingOptions());
        boolean exists = false;
        for (Customer c : allCustomers) {
            if (c.getId().equals(orderRequest.getCustomerId())) {
                exists = true;
            }
        }
        if (!exists) {
            return ResponseEntity.badRequest().build();
        }

        boolean valid = false;
        String item = orderRequest.getItem();
        for (MenuItem m : Order.MenuItem.values()) {
            if (m.name().equalsIgnoreCase(item)) {
                valid = true;
            }
        }

        if (!valid) {
            return ResponseEntity.badRequest().build();
        }

        // Find the existing order and update it
        Order existingOrder = null;
        for (Order order : allOrders) {
            if (order.getId().equals(orderId)) {
                existingOrder = order;
                break;
            }
        }

        if (existingOrder == null) {
            return ResponseEntity.badRequest().build();
        }

        existingOrder.setItem(MenuItem.valueOf(orderRequest.getItem()));
        existingOrder.setCustomerId(orderRequest.getCustomerId());
        existingOrder.setOrderedOn(LocalDate.now());
        var returned = orderService.saveOrder(existingOrder);
        return ResponseEntity.ok(returned);

    }

    @DeleteMapping("orders/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable("orderId") UUID orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}
