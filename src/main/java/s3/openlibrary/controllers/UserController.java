package s3.openlibrary.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.requests.CreateUserRequest;
import s3.openlibrary.controllers.requests.UpdateUserRequest;
import s3.openlibrary.entities.User;
import s3.openlibrary.repositories.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/users")
public class UserController {
    UserRepository userRepository;

    public UserController(UserRepository userRepository) {this.userRepository = userRepository;}

    @GetMapping
    public List<User> index() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User show(@PathVariable("id") Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No user found with id '" + id + "'"));
    }

    @PostMapping
    public ResponseEntity<User> store(@Valid @RequestBody CreateUserRequest request) {
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        User newUser = userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Integer id, @Valid @RequestBody UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No user found with id '" + id + "'"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        User changedUser = userRepository.save(user);

        return ResponseEntity.status(HttpStatus.OK).body(changedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable Integer id) {
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
