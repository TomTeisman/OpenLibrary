package s3.openlibrary.controllers.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OpenLibraryWorkResponse {
    @JsonProperty("title")
    private String title;

    @JsonProperty("description")
    private Object description;

    @JsonProperty("key")
    private String key;

    @JsonProperty("authors")
    private List<Object> authors;
}
