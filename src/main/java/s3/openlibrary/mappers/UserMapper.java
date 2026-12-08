package s3.openlibrary.mappers;

import s3.openlibrary.controllers.responses.*;
import s3.openlibrary.entities.*;

public class UserMapper {
    private UserMapper() {}

    public static UserResponse toResponse(User user) {
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }
}
