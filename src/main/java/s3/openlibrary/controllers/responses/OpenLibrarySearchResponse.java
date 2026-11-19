package s3.openlibrary.controllers.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import s3.openlibrary.domain.OpenLibraryBook;

import java.util.List;

@Getter
@Setter
public class OpenLibrarySearchResponse {
    @JsonProperty("numFound")
    private Integer numFound;

    @JsonProperty("docs")
    private List<OpenLibraryBook> books;
}
