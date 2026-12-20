package com.example.cinema.controller.api;

import com.example.cinema.controller.dto.BookingRequest;
import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Sessions (guest)", description = "Viewing sessions and booking tickets")
@RequestMapping("/sessions")
public interface GuestApi {

    @Operation(summary = "List sessions",
            description = "Returns all cinema sessions with movie, time, hall and base price.")
    @ApiResponse(responseCode = "200", description = "List returned")
    @GetMapping
    List<Session> sessions();

    @Operation(summary = "Get session",
            description = "Returns one session by its identifier.")
    @ApiResponse(responseCode = "200", description = "Session found")
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @GetMapping("/{id}")
    Session getSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);

    @Operation(summary = "List seats of a session",
            description = "Returns all seats of the session with their row, number and booking status.")
    @ApiResponse(responseCode = "200", description = "Seats returned")
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @GetMapping("/{id}/seats")
    List<Seat> getSeats(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);

    @Operation(summary = "Book a ticket",
            description = "Books a free seat of the session for the given customer. "
                    + "The price is calculated by the price policy (last row costs 30% more).")
    @ApiResponse(responseCode = "201", description = "Ticket created")
    @ApiResponse(responseCode = "400",
            description = "Missing seat, blank customer name, or the seat belongs to another session",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Invalid request", "status": 400, "detail": "Please enter customer name"}
                        """)))
    @ApiResponse(responseCode = "404", description = "Session or seat does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @ApiResponse(responseCode = "409", description = "Seat is already booked",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Conflict", "status": 409, "detail": "The seat is already reserved, please choose another"}
                        """)))
    @PostMapping("/{id}/book")
    ResponseEntity<Ticket> book(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = BookingRequest.class),
                            examples = @ExampleObject(value = """
                                {"seatId": 7, "customerName": "Olena"}
                                """)))
            @RequestBody BookingRequest request);
}