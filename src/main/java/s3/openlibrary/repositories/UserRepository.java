package s3.openlibrary.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import s3.openlibrary.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {}
