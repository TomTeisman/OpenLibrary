package s3.openlibrary.controllers;

import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.entities.Book;
import s3.openlibrary.services.BookService;

import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> getBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookResponse getBook(@PathVariable("id") String id) {
        return bookService.getBookById(Integer.valueOf(id));
    }

    @PostMapping
    public BookResponse createNewBook(@RequestBody Book book) {
        return bookService.createNewBook(book);
    }
}
