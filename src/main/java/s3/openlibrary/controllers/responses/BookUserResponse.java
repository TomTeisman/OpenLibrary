package s3.openlibrary.controllers.responses;

import s3.openlibrary.domain.ReadingStatus;

public record BookUserResponse(
        BookResponse book,
        ReadingStatus readingStatus,
        Integer totalPages,
        Integer currentPage
) {}
