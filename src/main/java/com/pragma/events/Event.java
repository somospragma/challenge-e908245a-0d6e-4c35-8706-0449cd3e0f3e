package com.pragma.events;

public class Event {
    private String id;
    private String source;
    private double amount;
    private String paymentMethod;
    private String status;

    public Event(String id, String source, double amount, String paymentMethod, String status) {
        this.id = id;
        this.source = source;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    // Getters and setters
}