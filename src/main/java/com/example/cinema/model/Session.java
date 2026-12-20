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
public class Session {

    @Schema(description = "Session identifier", example = "1")
    private Long id;

    @Schema(description = "Movie title", example = "Dune")
    private String movieTitle;

    @Schema(description = "Start date and time", example = "2026-12-05 18:00")
    private String startTime;

    @Schema(description = "Hall number (1-6)", example = "1")
    private int hall;

    @Schema(description = "Base ticket price", example = "150.0")
    private double price;
}
