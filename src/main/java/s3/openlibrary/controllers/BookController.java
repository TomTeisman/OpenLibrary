package s3.openlibrary.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import s3.openlibrary.controllers.responses.BookResponse;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final RestClient restClient;

    public BookController() {
        this.restClient = RestClient.builder().build();
    }

    @GetMapping("/{name}")
    public BookResponse getBookByName(@PathVariable("name") String name) {
        String encodedName = URLEncoder.encode(name, StandardCharsets.UTF_8);

        return restClient.get()
                .uri("https://openlibrary.org/search.json?q=" + encodedName + "&fields=author_name,title,isbn,olid")
                .retrieve()
                .body(BookResponse.class);
    }
}
