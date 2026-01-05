package de.tum.in.ase.eist.model;

import java.time.LocalDate;
import java.util.UUID;

public class Order {
    private UUID id;
    private UUID customerId;
    private MenuItem item;
    private LocalDate orderedOn;

    public Order() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public MenuItem getItem() {
        return item;
    }
    
    public void setItem(MenuItem item) {
        this.item = item;
    }

    public LocalDate getOrderedOn() {
        return orderedOn;
    }

    public void setOrderedOn(LocalDate orderedOn) {
        this.orderedOn = orderedOn;
    }

    public enum MenuItem {
        Pizza, Spaghetti, Hamburger
    }

    public static class OrderRequest {
        private UUID customerId;
        private String item;

        public OrderRequest() {}

        public UUID getCustomerId() {
            return customerId;
        }

        public void setCustomerId(UUID customerId) {
            this.customerId = customerId;
        }

        public String getItem() {
            return item;
        }

        public void setItem(String item) {
            this.item = item;
        }
    }
}
