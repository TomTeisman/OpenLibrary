package s3.openlibrary.mappers;

import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.BookUserResponse;
import s3.openlibrary.entities.BookUser;

public class BookUserMapper {
    private BookUserMapper() {}

    public static BookUserResponse toResponse(BookUser bookUser) {
        BookResponse bookResponse = BookMapper.toResponse(bookUser.getBook());

        return new BookUserResponse(
            bookResponse,
            bookUser.getReadingStatus(),
            bookUser.getTotalPages(),
            bookUser.getCurrentPage()
        );
    }
}
