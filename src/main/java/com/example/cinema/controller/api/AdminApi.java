package com.example.cinema.controller.api;

import com.example.cinema.controller.dto.PageResponse;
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

@Tag(name = "Admin", description = "Managing sessions and tickets")
@RequestMapping("/admin")
public interface AdminApi {

    // sessions
    @Operation(summary = "Search sessions",
            description = "Returns one page of sessions. All filters are optional and combined with AND: "
                    + "movie is a case-insensitive part of the title, hall is an exact match, "
                    + "minPrice and maxPrice limit the base price.")
    @ApiResponse(responseCode = "200", description = "Page returned")
    @ApiResponse(responseCode = "400", description = "Invalid page or size",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Invalid request", "status": 400, "detail": "Please enter customer name"}
                        """)))
    @GetMapping("/sessions")
    PageResponse<Session> sessions(
            @Parameter(description = "Part of the movie title", example = "dune")
            @RequestParam(name = "movie", required = false) String movie,
            @Parameter(description = "Hall number", example = "1")
            @RequestParam(name = "hall", required = false) Integer hall,
            @Parameter(description = "Minimum base price", example = "100")
            @RequestParam(name = "minPrice", required = false) Double minPrice,
            @Parameter(description = "Maximum base price", example = "200")
            @RequestParam(name = "maxPrice", required = false) Double maxPrice,
            @Parameter(description = "Page number, starting from 0", example = "0")
            @RequestParam(name = "page", defaultValue = "0") int page,
            @Parameter(description = "Page size, from 1 to 100", example = "10")
            @RequestParam(name = "size", defaultValue = "10") int size);

    @Operation(summary = "Get session", description = "Returns one session by its identifier.")
    @ApiResponse(responseCode = "200", description = "Session found")
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @GetMapping("/sessions/{id}")
    Session getSession(@PathVariable("id") Long id);

    @Operation(summary = "Create session",
            description = "Creates a session and generates its seats. Hall must be 1-6, price positive.")
    @ApiResponse(responseCode = "201", description = "Session created")
    @ApiResponse(responseCode = "400", description = "Invalid session data",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Invalid request", "status": 400, "detail": "Please enter customer name"}
                        """)))
    @PostMapping("/sessions")
    ResponseEntity<Session> createSession(@RequestBody Session session);

    @Operation(summary = "Replace session",
            description = "Fully updates movie, time, hall and price. The id cannot be changed.")
    @ApiResponse(responseCode = "200", description = "Session updated")
    @ApiResponse(responseCode = "400", description = "Invalid session data",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Invalid request", "status": 400, "detail": "Please enter customer name"}
                        """)))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @PutMapping("/sessions/{id}")
    Session updateSession(@Parameter(description = "Session identifier", example = "1")
                          @PathVariable("id") Long id,
                          @RequestBody Session session);

    @DeleteMapping("sessions/{id}")
    ResponseEntity<Void> deleteSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);

    // tickets
    @Operation(summary = "List tickets", description = "Returns all sold tickets.")
    @ApiResponse(responseCode = "200", description = "List returned")
    @GetMapping("/tickets")
    List<Ticket> tickets();

    @Operation(summary = "Get ticket", description = "Returns one ticket by its identifier.")
    @ApiResponse(responseCode = "200", description = "Ticket found")
    @ApiResponse(responseCode = "404", description = "Ticket does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @GetMapping("/tickets/{id}")
    Ticket getTicket(
            @Parameter(description = "Ticket identifier", example = "1")
            @PathVariable("id") Long id);

    @Operation(summary = "Delete ticket",
            description = "Deletes the ticket and makes its seat free again.")
    @ApiResponse(responseCode = "204", description = "Ticket deleted")
    @ApiResponse(responseCode = "404", description = "Ticket does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
            examples = @ExampleObject(value = """
                        {"title": "Resource not found", "status": 404, "detail": "Seat with id 9999 not found"}
                        """)))
    @DeleteMapping("/tickets/{id}")
    ResponseEntity<Void> deleteTicket(
            @Parameter(description = "Ticket identifier", example = "1")
            @PathVariable("id") Long id);
}
