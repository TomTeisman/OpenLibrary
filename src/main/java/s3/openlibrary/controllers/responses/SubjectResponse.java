package s3.openlibrary.controllers.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SubjectResponse {
    @JsonProperty("key")
    private String key;

    @JsonProperty("name")
    private String name;

    @JsonProperty("work_count")
    private Integer workCount;

    @JsonProperty("works")
    private List<Object> works;
}
