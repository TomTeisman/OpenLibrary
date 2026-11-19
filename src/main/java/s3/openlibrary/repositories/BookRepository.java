package s3.openlibrary.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import s3.openlibrary.entities.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {}
