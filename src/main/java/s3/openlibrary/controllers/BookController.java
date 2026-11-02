package s3.openlibrary.controllers;

import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.WorkResponse;
import s3.openlibrary.services.OpenLibraryService;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final OpenLibraryService openLibraryService;

    public BookController(OpenLibraryService openLibraryService) {
        this.openLibraryService = openLibraryService;
    }

    @CrossOrigin
    @GetMapping("/name/{name}")
    public BookResponse getBookByName(@PathVariable("name") String name) {
        return openLibraryService.searchBook(name);
    }

    @CrossOrigin
    @GetMapping("/olid/{olid}")
    public WorkResponse getBookByOLID(@PathVariable("olid") String olid) {
        return openLibraryService.getBookByOLID(olid);
    }
}
