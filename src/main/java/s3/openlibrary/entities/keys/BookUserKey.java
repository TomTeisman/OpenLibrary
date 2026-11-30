package s3.openlibrary.entities.keys;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Embeddable
public class BookUserKey implements Serializable {
    @Column(name = "book_id")
    Integer book_id;

    @Column(name = "user_id")
    Integer user_id;
}
