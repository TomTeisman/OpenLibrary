package s3.openlibrary.controllers.responses;

public record BookResponse(
    Integer id,
    String olid,
    String title,
    String description
) {}
