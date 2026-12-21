package com.example.cinema.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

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
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime startTime;

    @Schema(description = "Hall number (1-6)", example = "1")
    private Integer hall;

    @Schema(description = "Base ticket price", example = "150.0")
    private Double price;
}
