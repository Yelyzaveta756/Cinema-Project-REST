package com.example.cinema.controller.api;

public final class ApiExamples {

    private ApiExamples() {}

    // media types
    public static final String MERGE_PATCH = "application/merge-patch+json";
    public static final String JSON_PATCH = "application/json-patch+json";


    public static final String SESSION = """
            {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 150.0}
            """;

    public static final String SESSION_LIST = """
            [
              {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 150.0},
              {"id": 2, "movieTitle": "Batman", "startTime": "2026-12-05 20:30", "hall": 2, "price": 180.0}
            ]
            """;

    public static final String SESSION_PAGE = """
            {
              "content": [
                {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 150.0}
              ],
              "page": 0,
              "size": 10,
              "totalElements": 1,
              "totalPages": 1
            }
            """;

    public static final String SESSION_CREATE_BODY = """
            {"movieTitle": "Oppenheimer", "startTime": "2026-12-12 19:00", "hall": 3, "price": 190}
            """;

    public static final String SESSION_CREATED = """
            {"id": 4, "movieTitle": "Oppenheimer", "startTime": "2026-12-12 19:00", "hall": 3, "price": 190.0}
            """;

    public static final String SESSION_UPDATE_BODY = """
            {"movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 175}
            """;

    public static final String SESSION_UPDATED = """
            {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 175.0}
            """;

    public static final String MERGE_PATCH_BODY = """
            {"price": 175}
            """;

    public static final String JSON_PATCH_BODY = """
            [{"op": "replace", "path": "/price", "value": 175}]
            """;


    public static final String SEAT_LIST = """
            [
              {"id": 1, "session": {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 150.0}, "row": 1, "number": 1, "booked": false},
              {"id": 2, "session": {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 150.0}, "row": 1, "number": 2, "booked": true}
            ]
            """;

    public static final String BOOKING_BODY = """
            {"seatId": 7, "customerName": "Olena"}
            """;

    public static final String TICKET = """
            {
              "id": 1,
              "seat": {
                "id": 7,
                "session": {"id": 1, "movieTitle": "Dune", "startTime": "2026-12-05 18:00", "hall": 1, "price": 150.0},
                "row": 1,
                "number": 7,
                "booked": true
              },
              "customerName": "Olena",
              "price": 150.0
            }
            """;

    public static final String TICKET_LIST = "[" + TICKET + "]";


    public static final String NOT_FOUND_SESSION = """
            {"title": "Not Found", "status": 404, "detail": "Session with id 123 not found"}
            """;

    public static final String NOT_FOUND_SEAT = """
            {"title": "Not Found", "status": 404, "detail": "Seat with id 123 not found"}
            """;

    public static final String NOT_FOUND_TICKET = """
            {"title": "Not Found", "status": 404, "detail": "Ticket with id 123 not found"}
            """;

    public static final String BAD_PAGE = """
            {"title": "Bad Request", "status": 400, "detail": "page must be 0 or greater"}
            """;

    public static final String BAD_SIZE = """
            {"title": "Bad Request", "status": 400, "detail": "size must be between 1 and 100"}
            """;

    public static final String BAD_HALL = """
            {"title": "Bad Request", "status": 400, "detail": "hall must be between 1 and 6"}
            """;

    public static final String BAD_PRICE = """
            {"title": "Bad Request", "status": 400, "detail": "price must be positive"}
            """;

    public static final String BAD_TITLE = """
            {"title": "Bad Request", "status": 400, "detail": "movieTitle must not be empty"}
            """;

    public static final String BAD_PRICE_RANGE = """
            {"title": "Bad Request", "status": 400, "detail": "minPrice must not be greater than maxPrice"}
            """;

    public static final String BAD_PARAM_TYPE = """
            {"title": "Bad Request", "status": 400, "detail": "Parameter 'page' must be a number"}
            """;

    public static final String BAD_PATCH_OPERATION = """
            {"title": "Bad Request", "status": 400, "detail": "Patch cannot be applied: no such path in target JSON document"}
            """;

    public static final String BAD_CUSTOMER_NAME = """
            {"title": "Bad Request", "status": 400, "detail": "Please enter customer name"}
            """;

    public static final String BAD_SEAT_SESSION = """
            {"title": "Bad Request", "status": 400, "detail": "Seat does not belong to this session"}
            """;

    public static final String CONFLICT_SEAT = """
            {"title": "Conflict", "status": 409, "detail": "The seat is already reserved"}
            """;

    public static final String UNSUPPORTED_MEDIA = """
            {"title": "Unsupported Media Type", "status": 415, "detail": "Content-Type 'application/json' is not supported."}
            """;
}
