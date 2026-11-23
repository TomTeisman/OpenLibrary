package s3.openlibrary.controllers;

import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.responses.OpenLibrarySearchResponse;
import s3.openlibrary.controllers.responses.OpenLibraryWorkResponse;
import s3.openlibrary.services.OpenLibraryService;

@RestController
@RequestMapping("/api/openlibrary")
public class OpenLibraryController {
    OpenLibraryService openLibraryService;

    public OpenLibraryController(OpenLibraryService openLibraryService) {
        this.openLibraryService = openLibraryService;
    }

    @GetMapping("/search/{query}")
    public OpenLibrarySearchResponse search(@PathVariable("query") String query) {
        return openLibraryService.searchBook(query);
    }

    @GetMapping("/{olid}")
    public OpenLibraryWorkResponse getWorkByOlid(@PathVariable("olid") String olid) {
        return openLibraryService.getBookByOLID(olid);
    }
}
