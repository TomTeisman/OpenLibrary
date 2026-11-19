package s3.openlibrary.services;

import org.springframework.stereotype.Service;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.entities.Book;
import s3.openlibrary.repositories.BookRepository;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponse> getAllBooks() {
        List<Book> books = bookRepository.findAll();

        return books.stream().map(this::convertToBookResponse).toList();
    }

    /**
     * Convert a Book entity object into a BookResponse object
     *
     * @param book The book entity object to convert
     */
    public BookResponse convertToBookResponse(Book book) {
        BookResponse bookResponse = new BookResponse();

        bookResponse.setTitle(book.getTitle());
        bookResponse.setDescription(book.getDescription());
        bookResponse.setOlid(book.getOlid());

        return bookResponse;
    }
}