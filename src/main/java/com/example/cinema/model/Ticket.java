package com.example.cinema.model;

public class Ticket {

    private Long id;
    private Seat seat;
    private String customerName;
    private double price;

    public Ticket() {}

    public Ticket(Long id, Seat seat, String customerName, double price) {
        this.id = id;
        this.seat = seat;
        this.customerName = customerName;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Seat getSeat() { return seat; }
    public void setSeat(Seat seat) { this.seat = seat; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}