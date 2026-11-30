package s3.openlibrary.controllers.responses;

import java.util.List;

public record UserResponse(
    Integer id,
    String name,
    String email,
    List<BookUserResponse> books
) {}
