package s3.openlibrary.controllers;

import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.OpenLibrarySearchResponse;
import s3.openlibrary.controllers.responses.WorkResponse;
import s3.openlibrary.services.BookService;
import s3.openlibrary.services.OpenLibraryService;

import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final OpenLibraryService openLibraryService;
    private final BookService bookService;

    public BookController(OpenLibraryService openLibraryService, BookService bookService) {
        this.openLibraryService = openLibraryService;
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> getBookByName(@RequestParam(value = "search", required = false) String searchQuery) {
        if (searchQuery != null) {
            return openLibraryService.searchBook(searchQuery);
        }

        return bookService.getAllBooks();
    }

    @GetMapping("/{olid}")
    public WorkResponse getBookByOLID(@PathVariable("olid") String olid) {
        return openLibraryService.getBookByOLID(olid);
    }
}
