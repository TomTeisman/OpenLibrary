package s3.openlibrary.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import s3.openlibrary.entities.BookUser;
import s3.openlibrary.entities.keys.BookUserKey;

public interface BookUserRepository extends JpaRepository<BookUser, BookUserKey> {}
