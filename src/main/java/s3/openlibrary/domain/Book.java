package s3.openlibrary.domain;

import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@Getter
@Setter
public class Book {
    @JsonProperty("title")
    private String name;

    @JsonProperty("author_name")
    private List<String> authors;

    @JsonProperty("key")
    private String key;
}
