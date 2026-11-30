package s3.openlibrary.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import s3.openlibrary.domain.ReadingStatus;
import s3.openlibrary.entities.keys.BookUserKey;

@Getter
@Setter
@Entity
@Table(name = "book_user")
public class BookUser {
    @EmbeddedId
    BookUserKey id;

    @ManyToOne
    @MapsId("bookId")
    @JoinColumn(name = "book_id")
    @JsonBackReference("book-bookUsers")
    Book book;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    @JsonBackReference("user-bookUsers")
    User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "reading_status")
    ReadingStatus readingStatus;

    @Column(name = "total_pages")
    Integer totalPages;

    @Column(name = "current_page")
    Integer currentPage;
}
