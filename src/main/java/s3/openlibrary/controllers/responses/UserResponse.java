package s3.openlibrary.controllers.responses;

public record UserResponse(
    Integer id,
    String name,
    String email
) {}
