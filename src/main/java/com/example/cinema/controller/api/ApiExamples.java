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
            {"detail": "Session with id 123 not found", "status": 404, "title": "Not Found"}
            """;

    public static final String NOT_FOUND_SEAT = """
            {"detail": "Seat with id 123 not found", "status": 404, "title": "Not Found"}
            """;

    public static final String NOT_FOUND_TICKET = """
            {"detail": "Ticket with id 123 not found", "status": 404, "title": "Not Found"}
            """;

    public static final String BAD_PAGE = """
            {"detail": "page must be 0 or greater", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_SIZE = """
            {"detail": "size must be between 1 and 100", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_HALL = """
            {"detail": "hall must be between 1 and 6", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_PRICE = """
            {"detail": "price must be positive", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_TITLE = """
            {"detail": "movieTitle must not be empty", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_PRICE_RANGE = """
            {"detail": "minPrice must not be greater than maxPrice", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_PARAM_TYPE = """
        {"detail": "Failed to convert 'page' with value: 'd'", "status": 400, "title": "Bad Request"}
        """;

    public static final String BAD_PATCH_OPERATION = """
            {"detail": "Patch cannot be applied: no such path in target JSON document", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_CUSTOMER_NAME = """
            {"detail": "Please enter customer name", "status": 400, "title": "Bad Request"}
            """;

    public static final String BAD_SEAT_SESSION = """
            {"detail": "Seat does not belong to this session", "status": 400, "title": "Bad Request"}
            """;

    public static final String CONFLICT_SEAT = """
            {"detail": "The seat is already reserved", "status": 409, "title": "Conflict"}
            """;

    public static final String UNSUPPORTED_MEDIA = """
            {"detail": "Content-Type 'application/json' is not supported.", "status": 415, "title": "Unsupported Media Type"}
            """;
}
