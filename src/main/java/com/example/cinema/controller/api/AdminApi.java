package com.example.cinema.controller.api;

import com.example.cinema.controller.dto.PageResponse;
import com.example.cinema.model.Session;
import com.example.cinema.model.Ticket;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

@Tag(name = "Admin", description = "Managing sessions and tickets")
@RequestMapping(value = "/admin", produces = MediaType.APPLICATION_JSON_VALUE)
public interface AdminApi {

    // sessions
    @ApiResponse(responseCode = "200", description = "Page returned",
            content = @Content(examples = @ExampleObject(value = ApiExamples.SESSION_PAGE)))
    @ApiResponse(responseCode = "400", description = "Invalid page, size, price range or parameter type",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Negative page", value = ApiExamples.BAD_PAGE),
                            @ExampleObject(name = "Size out of range", value = ApiExamples.BAD_SIZE),
                            @ExampleObject(name = "minPrice above maxPrice", value = ApiExamples.BAD_PRICE_RANGE),
                            @ExampleObject(name = "Not a number", value = ApiExamples.BAD_PARAM_TYPE)}))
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


    @Operation(operationId = "adminGetSession", summary = "Get session",
            description = "Returns one session by its identifier.")
    @ApiResponse(responseCode = "200", description = "Session found",
            content = @Content(schema = @Schema(implementation = Session.class),
                    examples = @ExampleObject(value = ApiExamples.SESSION)))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @GetMapping("/sessions/{id}")
    Session getSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);


    @Operation(summary = "Create session",
            description = "Creates a session and generates its seats (5 rows of 10). "
                    + "The id in the body is ignored. Hall must be 1-6, price must be positive.")
    @ApiResponse(responseCode = "201", description = "Session created",
            content = @Content(schema = @Schema(implementation = Session.class),
                    examples = @ExampleObject(value = ApiExamples.SESSION_CREATED)))
    @ApiResponse(responseCode = "400", description = "Invalid session data",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Empty title", value = ApiExamples.BAD_TITLE),
                            @ExampleObject(name = "Hall out of range", value = ApiExamples.BAD_HALL),
                            @ExampleObject(name = "Non-positive price", value = ApiExamples.BAD_PRICE)}))
    @PostMapping("/sessions")
    ResponseEntity<Session> createSession(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(schema = @Schema(implementation = Session.class),
                            examples = @ExampleObject(value = ApiExamples.SESSION_CREATE_BODY)))
            @RequestBody Session session);


    @Operation(summary = "Replace session",
            description = "Fully updates movie, time, hall and price. The id cannot be changed.")
    @ApiResponse(responseCode = "200", description = "Session updated",
            content = @Content(schema = @Schema(implementation = Session.class),
                    examples = @ExampleObject(value = ApiExamples.SESSION_UPDATED)))
    @ApiResponse(responseCode = "400", description = "Invalid session data",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Empty title", value = ApiExamples.BAD_TITLE),
                            @ExampleObject(name = "Hall out of range", value = ApiExamples.BAD_HALL),
                            @ExampleObject(name = "Non-positive price", value = ApiExamples.BAD_PRICE)}))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @PutMapping("/sessions/{id}")
    Session updateSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(schema = @Schema(implementation = Session.class),
                            examples = @ExampleObject(value = ApiExamples.SESSION_UPDATE_BODY)))
            @RequestBody Session session);


    @Operation(summary = "Partially update session (JSON Merge Patch, RFC 7386)",
            description = "Send only the fields to change with Content-Type application/merge-patch+json, "
                    + "for example {\"price\": 175}. A field set to null is removed. "
                    + "The result is validated like a normal update. "
                    + "The same URL is used for JSON Merge Patch; the method is chosen by Content-Type.")
    @ApiResponse(responseCode = "200", description = "Session updated",
            content = @Content(schema = @Schema(implementation = Session.class),
                    examples = @ExampleObject(value = ApiExamples.SESSION_UPDATED)))
    @ApiResponse(responseCode = "400", description = "Malformed patch or invalid result",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                        @ExampleObject(name = "Hall out of range", value = ApiExamples.BAD_HALL),
                        @ExampleObject(name = "Non-positive price", value = ApiExamples.BAD_PRICE)}))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @ApiResponse(responseCode = "415", description = "Content-Type is not application/merge-patch+json",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.UNSUPPORTED_MEDIA)))
    @PatchMapping(value = "/sessions/{id}", consumes = ApiExamples.MERGE_PATCH)
    Session mergePatchSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(mediaType = ApiExamples.MERGE_PATCH,
                            schema = @Schema(type = "object"),
                            examples = @ExampleObject(value = ApiExamples.MERGE_PATCH_BODY)))
            @RequestBody String patch);


    @Operation(summary = "Partially update session (JSON Patch, RFC 6902)",
            description = "Send an array of operations (add, remove, replace, move, copy, test) with "
                    + "Content-Type application/json-patch+json, for example "
                    + "[{\"op\":\"replace\",\"path\":\"/price\",\"value\":175}]. "
                    + "The result is validated like a normal update. "
                    + "The same URL is used for JSON Patch; the method is chosen by Content-Type.")
    @ApiResponse(responseCode = "200", description = "Session updated",
            content = @Content(schema = @Schema(implementation = Session.class),
                    examples = @ExampleObject(value = ApiExamples.SESSION_UPDATED)))
    @ApiResponse(responseCode = "400", description = "Malformed patch, failed operation or invalid result",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Failed operation", value = ApiExamples.BAD_PATCH_OPERATION),
                            @ExampleObject(name = "Invalid result", value = ApiExamples.BAD_HALL)}))
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @ApiResponse(responseCode = "415", description = "Content-Type is not application/json-patch+json",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.UNSUPPORTED_MEDIA)))
    @PatchMapping(value = "/sessions/{sessionId}", consumes = ApiExamples.JSON_PATCH)
    Session jsonPatchSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("sessionId") Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(mediaType = ApiExamples.JSON_PATCH,
                            schema = @Schema(type = "array"),
                            examples = @ExampleObject(value = ApiExamples.JSON_PATCH_BODY)))
            @RequestBody String patch);


    @Operation(summary = "Delete session",
            description = "Deletes the session by its identifier.")
    @ApiResponse(responseCode = "204", description = "Session deleted")
    @ApiResponse(responseCode = "404", description = "Session does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_SESSION)))
    @DeleteMapping("/sessions/{id}")
    ResponseEntity<Void> deleteSession(
            @Parameter(description = "Session identifier", example = "1")
            @PathVariable("id") Long id);


    // tickets
    @Operation(summary = "List tickets",
            description = "Returns all sold tickets.")
    @ApiResponse(responseCode = "200", description = "List returned",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = Ticket.class)),
                    examples = @ExampleObject(value = ApiExamples.TICKET_LIST)))
    @GetMapping("/tickets")
    List<Ticket> tickets();


    @Operation(summary = "Get ticket",
            description = "Returns one ticket by its identifier.")
    @ApiResponse(responseCode = "200", description = "Ticket found",
            content = @Content(schema = @Schema(implementation = Ticket.class),
                    examples = @ExampleObject(value = ApiExamples.TICKET)))
    @ApiResponse(responseCode = "404", description = "Ticket does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_TICKET)))
    @GetMapping("/tickets/{id}")
    Ticket getTicket(
            @Parameter(description = "Ticket identifier", example = "1")
            @PathVariable("id") Long id);


    @Operation(summary = "Delete ticket",
            description = "Deletes the ticket and makes its seat free again.")
    @ApiResponse(responseCode = "204", description = "Ticket deleted")
    @ApiResponse(responseCode = "404", description = "Ticket does not exist",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = ApiExamples.NOT_FOUND_TICKET)))
    @DeleteMapping("/tickets/{id}")
    ResponseEntity<Void> deleteTicket(
            @Parameter(description = "Ticket identifier", example = "1")
            @PathVariable("id") Long id);
}