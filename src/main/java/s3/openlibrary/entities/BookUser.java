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
    @MapsId("book_id")
    @JoinColumn(name = "book_id")
    @JsonBackReference("book-bookUsers")
    Book book;

    @ManyToOne
    @MapsId("user_id")
    @JoinColumn(name = "user_id")
    @JsonBackReference("user-bookUsers")
    User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "reading_status")
    ReadingStatus reading_status;

    Integer total_pages;
    Integer current_page;
}
