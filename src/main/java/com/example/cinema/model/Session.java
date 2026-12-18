package com.example.cinema.model;

public class Session {

    private Long id;
    private String movieTitle;
    private String startTime;
    private int hall;
    private double price;

    public Session() {}

    public Session(Long id, String movieTitle, String startTime, int hall, double price) {
        this.id = id;
        this.movieTitle = movieTitle;
        this.startTime = startTime;
        this.hall = hall;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public int getHall() { return hall; }
    public void setHall(int hall) { this.hall = hall; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
