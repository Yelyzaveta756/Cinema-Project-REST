package com.example.cinema.controller.api;

import com.example.cinema.controller.dto.BookingRequest;
import com.example.cinema.model.Seat;
import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Sessions (guest)", description = "Viewing sessions and booking tickets")
@RequestMapping(value = "/sessions", produces = MediaType.APPLICATION_JSON_VALUE)
public interface GuestApi {

    @Operation(summary = "List sessions",
            description = "Returns all cinema sessions with movie, time, hall and base price.")
    @ApiResponse(responseCode = "200", description = "List returned",
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    array = @ArraySchema(schema = @Schema(implementation = Session.class)),
                    examples = @ExampleObject(value = ApiExamples.SESSION_LIST)))
    @GetMapping
    List<Session> sessions();

    @Operation(summary = "Get session",
            description = "Returns one session by its identifier.")
    @ApiResponse(responseCode = "200", description = "Session found",
            content = @Content(schema = @Schema(implementation = Session.class),
                    examples = @ExampleObject(value = ApiExamples.SESSION)))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @GetMapping("/{id}")
    Session getSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);

    @Operation(summary = "List seats of a session",
            description = "Returns all seats of the session with their row, number and booking status. "
                    + "The seat id from this list is used to book a ticket.")
    @ApiResponse(responseCode = "200", description = "Seats returned",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = Seat.class)),
                    examples = @ExampleObject(value = ApiExamples.SEAT_LIST)))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @GetMapping("/{id}/seats")
    List<Seat> getSeats(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);

    @Operation(summary = "Book a ticket",
            description = "Books a free seat of the session for the given customer. "
                    + "The price is calculated by the price policy (last row costs 30% more).")
    @ApiResponse(responseCode = "201", description = "Ticket created",
            headers = @Header(name = "Location", description = "URL of the created ticket",
                    schema = @Schema(type = "string", example = "/admin/tickets/1")),
            content = @Content(schema = @Schema(implementation = Ticket.class),
                    examples = @ExampleObject(value = ApiExamples.TICKET)))
    @ApiResponse(responseCode = "400",
            description = "Missing seat, blank customer name, or the seat belongs to another session",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Blank customer name", value = ApiExamples.BAD_CUSTOMER_NAME),
                            @ExampleObject(name = "Seat from another session", value = ApiExamples.BAD_SEAT_SESSION)
                    }))
    @ApiResponse(responseCode = "404", description = "Session or seat does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Session not found", value = ApiExamples.NOT_FOUND_SESSION),
                            @ExampleObject(name = "Seat not found", value = ApiExamples.NOT_FOUND_SEAT)
                    }))
    @ApiResponse(responseCode = "409", description = "Seat is already booked",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.CONFLICT_SEAT)))
    @PostMapping("/{id}/book")
    ResponseEntity<Ticket> book(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(schema = @Schema(implementation = BookingRequest.class),
                            examples = @ExampleObject(value = ApiExamples.BOOKING_BODY)))
            @RequestBody BookingRequest request);
}