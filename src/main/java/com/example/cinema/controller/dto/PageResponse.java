package com.example.cinema.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "One page of results")
public class PageResponse<T> {

    @Schema(description = "Items on this page")
    private List<T> content;

    @Schema(description = "Page number, starting from 0", example = "0")
    private int page;

    @Schema(description = "Requested page size", example = "10")
    private int size;

    @Schema(description = "Total number of items after filtering", example = "3")
    private long totalElements;

    @Schema(description = "Total number of pages", example = "1")
    private int totalPages;
}