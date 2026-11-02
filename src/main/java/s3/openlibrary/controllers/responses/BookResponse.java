package s3.openlibrary.controllers.responses;

import lombok.Getter;
import lombok.Setter;
import s3.openlibrary.domain.Book;

import java.util.List;

@Getter
@Setter
public class BookResponse {
    private Integer numFound;
    private List<Book> docs;
}
