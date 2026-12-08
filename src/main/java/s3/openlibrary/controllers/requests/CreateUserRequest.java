package s3.openlibrary.controllers.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateUserRequest {

    @NotBlank(message = "The name cannot be empty")
    @Size(max = 255, message = "The name field cannot contain more than 255 characters")
    private String name;

    @NotBlank(message = "The email cannot be empty")
    @Size(max = 255, message = "The email field cannot contain more than 255 characters")
    @Email
    private String email;
}
