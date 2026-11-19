package s3.openlibrary.controllers.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookResponse {
    @JsonProperty(value = "olid", required = false)
    private String olid;

    @JsonProperty(value = "title")
    private String title;

    @JsonProperty(value = "description")
    private String description;
}
