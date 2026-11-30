package s3.openlibrary.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String olid;
    private String title;
    private String description;

    @OneToMany(mappedBy = "book")
    @JsonManagedReference("book-bookUsers")
    private List<BookUser> users = new ArrayList<>();;
}
