package s3.openlibrary.controllers.requests;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import s3.openlibrary.domain.ReadingStatus;

@Getter
public class CreateBookUserRequest {
    @NotNull(message = "The readingStatus cannot be empty")
    private ReadingStatus readingStatus;

    @NotNull(message = "The totalPages cannot be empty")
    private Integer totalPages;

    private Integer currentPage;
}
