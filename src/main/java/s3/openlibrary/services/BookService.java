package s3.openlibrary.services;

import org.springframework.stereotype.Service;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.entities.Book;
import s3.openlibrary.repositories.BookRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Get all books from storage
     *
     * @return List<BookResponse>
     */
    public List<BookResponse> getAllBooks() {
        List<Book> books = bookRepository.findAll();

        return books.stream().map(this::convertToBookResponse).toList();
    }

    /**
     * Get a specific book from storage
     *
     * @param id Integer
     * @return BookResponse
     */
    public BookResponse getBookById(Integer id) {
        Optional<Book> book = bookRepository.findById(id);

        if (book.isEmpty()) {
            throw new NoSuchElementException("No book found with id '" + id + "'");
        }

        return this.convertToBookResponse(book.get());
    }

    /**
     * Create a new book in storage
     *
     * @param book Book entity
     * @return BookResponse
     */
    public BookResponse createNewBook(Book book) {
        Book bookEntry = bookRepository.save(book);

        return this.convertToBookResponse(bookEntry);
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