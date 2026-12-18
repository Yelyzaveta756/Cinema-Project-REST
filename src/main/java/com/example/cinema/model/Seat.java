package com.example.cinema.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Seat {

    private Long id;
    private Session session;
    private int row;
    private int number;
    private boolean booked;
}

