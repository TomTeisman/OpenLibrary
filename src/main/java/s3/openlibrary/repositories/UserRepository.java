package s3.openlibrary.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import s3.openlibrary.entities.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}
