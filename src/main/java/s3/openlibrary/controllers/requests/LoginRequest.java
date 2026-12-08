package s3.openlibrary.controllers.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class LoginRequest {

    @NotBlank
    String email;

    @NotBlank
    String password;
}
