package com.example.cinema.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Seat {

    @Schema(description = "Seat identifier", example = "7")
    private Long id;

    @Schema(description = "Session this seat belongs to")
    private Session session;

    @Schema(description = "Row number", example = "1")
    private int row;

    @Schema(description = "Seat number in the row", example = "7")
    private int number;

    @Schema(description = "Whether the seat is already booked", example = "false")
    private boolean booked;
}

