package com.example.cinema.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Schema(description = "Ticket identifier", example = "1")
    private Long id;

    @Schema(description = "Booked seat")
    private Seat seat;

    @Schema(description = "Customer name", example = "Olena")
    private String customerName;

    @Schema(description = "Final price with surcharge", example = "150.0")
    private double price;
}