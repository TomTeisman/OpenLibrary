package s3.openlibrary.mappers;

import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.entities.Book;

public class BookMapper {
    private BookMapper() {}

    public static BookResponse toResponse(Book book) {
        return new BookResponse(
            book.getId(),
            book.getOlid(),
            book.getTitle(),
            book.getDescription()
        );
    }
}
