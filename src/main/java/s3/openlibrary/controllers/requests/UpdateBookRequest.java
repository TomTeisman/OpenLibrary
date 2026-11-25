package s3.openlibrary.controllers.requests;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class UpdateBookRequest {
    @Size(max = 50, message = "The olid cannot contain more than 50 characters")
    private String olid;

    @Size(max = 255, message = "The title cannot contain more than 255 characters")
    private String title;

    private String description;
}
