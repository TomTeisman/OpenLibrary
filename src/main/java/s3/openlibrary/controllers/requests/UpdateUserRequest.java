package s3.openlibrary.controllers.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class UpdateUserRequest {

    @Size(max = 255, message = "The name field cannot contain more than 255 characters")
    private String name;

    @Size(max = 255, message = "The email field cannot contain more than 255 characters")
    @Email
    private String email;
}
