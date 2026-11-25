package s3.openlibrary.controllers.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateBookRequest {

    @NotBlank(message = "The olid cannot be empty")
    @Size(max = 50, message = "The olid cannot contain more than 50 characters")
    private String olid;

    @NotBlank(message = "The title cannot be empty")
    @Size(max = 255, message = "The title cannot contain more than 255 characters")
    private String title;

    @NotBlank(message = "The description cannot be empty")
    private String description;
}
