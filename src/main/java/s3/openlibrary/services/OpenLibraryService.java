package s3.openlibrary.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.SubjectResponse;
import s3.openlibrary.controllers.responses.WorkResponse;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class OpenLibraryService {
    private final RestClient restClient;
    private final String OpenLibraryUrl;

    public OpenLibraryService() {
        this.restClient = RestClient.builder().build();
        this.OpenLibraryUrl = "https://openlibrary.org/";
    }

    public SubjectResponse getSubjectByName(String name) {
        String encodedName = URLEncoder.encode(name, StandardCharsets.UTF_8);

        return restClient.get()
            .uri( this.OpenLibraryUrl + "subjects/" + encodedName + ".json")
            .retrieve()
            .body(SubjectResponse.class);
    }

    public BookResponse searchBook(String title) {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);

        return restClient.get()
            .uri(this.OpenLibraryUrl + "search.json?title=" + encodedTitle + "&fields=author_name,title,key")
            .retrieve()
            .body(BookResponse.class);
    }

    public WorkResponse getBookByOLID(String OLID) {
        return restClient.get()
            .uri(this.OpenLibraryUrl + "works/" + OLID + ".json")
            .retrieve()
            .body(WorkResponse.class);
    }
}
