package s3.openlibrary.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.OpenLibrarySearchResponse;
import s3.openlibrary.controllers.responses.SubjectResponse;
import s3.openlibrary.controllers.responses.WorkResponse;
import s3.openlibrary.domain.OpenLibraryBook;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class OpenLibraryService {
    private final RestClient restClient;
    private final String OpenLibraryUrl;

    public OpenLibraryService() {
        this.restClient = RestClient.builder().build();
        this.OpenLibraryUrl = "https://openlibrary.org/";
    }

    /**
     * Fetch a subject using its name
     *
     * @param name The name of the subject to fetch
     * @return SubjectResponse
     */
    public SubjectResponse getSubjectByName(String name) {
        String encodedName = URLEncoder.encode(name, StandardCharsets.UTF_8);

        return restClient.get()
            .uri( this.OpenLibraryUrl + "subjects/" + encodedName + ".json")
            .retrieve()
            .body(SubjectResponse.class);
    }

    /**
     * Fetch a book using its title
     *
     * @param title The title of the book to fetch
     */
    public List<BookResponse> searchBook(String title) {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);

        OpenLibrarySearchResponse openLibrarySearchResponse = restClient.get()
            .uri(this.OpenLibraryUrl + "search.json?title=" + encodedTitle + "&fields=author_name,title,key,description")
            .retrieve()
            .body(OpenLibrarySearchResponse.class);

        return openLibrarySearchResponse.getBooks().stream().map(this::convertToBookResponse).toList();
    }

    /**
     * Fetch a book using its OpenLibrary ID
     *
     * @param OLID The OpenLibrary ID of the book to fetch
     * @return WorkResponse
     */
    public WorkResponse getBookByOLID(String OLID) {
        return restClient.get()
            .uri(this.OpenLibraryUrl + "works/" + OLID + ".json")
            .retrieve()
            .body(WorkResponse.class);
    }

    /**
     * Convert an OpenLibraryBook object into a BookResponse object
     *
     * @param openLibraryBook The openLibraryBook object to convert
     */
    private BookResponse convertToBookResponse(OpenLibraryBook openLibraryBook) {
        BookResponse bookResponse = new BookResponse();

        // extract the OLID from the key field
        String bookOlid = openLibraryBook.getKey().split("/")[openLibraryBook.getKey().split("/").length - 1];

        bookResponse.setOlid(bookOlid);
        bookResponse.setTitle(openLibraryBook.getTitle());
        bookResponse.setDescription(openLibraryBook.getDescription());

        return bookResponse;
    }

}
