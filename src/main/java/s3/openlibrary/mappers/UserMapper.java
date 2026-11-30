package s3.openlibrary.mappers;

import s3.openlibrary.controllers.responses.*;
import s3.openlibrary.entities.*;

public class UserMapper {
    public static UserResponse toResponse(User user) {
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getBooks().stream()
                .map(bookUser -> new BookUserResponse(
                    new BookResponse(
                        bookUser.getBook().getId(),
                        bookUser.getBook().getOlid(),
                        bookUser.getBook().getTitle(),
                        bookUser.getBook().getDescription()
                    ),
                    bookUser.getReading_status(),
                    bookUser.getTotal_pages(),
                    bookUser.getCurrent_page()
                )).toList()
        );
    }
}
