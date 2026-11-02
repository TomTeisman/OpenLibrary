package s3.openlibrary.controllers;

import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.responses.SubjectResponse;
import s3.openlibrary.services.OpenLibraryService;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {
    private final OpenLibraryService openLibraryService;

    public SubjectController(OpenLibraryService openLibraryService) {
        this.openLibraryService = openLibraryService;
    }

    @GetMapping("/{name}")
    public SubjectResponse getSubjectByName(@PathVariable("name") String name) {
        return this.openLibraryService.getSubjectByName(name);
    }
}
