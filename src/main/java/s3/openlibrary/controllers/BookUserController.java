package s3.openlibrary.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.requests.CreateBookUserRequest;
import s3.openlibrary.controllers.requests.UpdateBookUserRequest;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.BookUserResponse;
import s3.openlibrary.entities.Book;
import s3.openlibrary.entities.BookUser;
import s3.openlibrary.entities.User;
import s3.openlibrary.entities.keys.BookUserKey;
import s3.openlibrary.mappers.BookMapper;
import s3.openlibrary.mappers.BookUserMapper;
import s3.openlibrary.repositories.BookRepository;
import s3.openlibrary.repositories.BookUserRepository;
import s3.openlibrary.repositories.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/users")
public class BookUserController {
    BookRepository bookRepository;
    UserRepository userRepository;
    BookUserRepository bookUserRepository;

    public BookUserController(BookRepository bookRepository, UserRepository userRepository, BookUserRepository bookUserRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.bookUserRepository = bookUserRepository;
    }

    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponse>> index(@PathVariable Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No user with id '" + id + "'"));

        List<BookResponse> response = user.getBooks().stream().map(BookUser::getBook).map(BookMapper::toResponse).toList();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{user_id}/books/{book_id}")
    public ResponseEntity<BookUserResponse> show(@PathVariable Integer user_id, @PathVariable Integer book_id) {
        BookUserKey key = new BookUserKey();

        key.setUserId(user_id);
        key.setBookId(book_id);

        BookUser bookUser = bookUserRepository.findById(key).orElseThrow(() -> new NoSuchElementException("No book with id '" + book_id + "' present in collection of user with id '" + user_id + "'"));

        return ResponseEntity.status(HttpStatus.OK).body(BookUserMapper.toResponse(bookUser));
    }

    @PostMapping("/{user_id}/books/{book_id}")
    public ResponseEntity<BookUserResponse> store(@PathVariable Integer user_id, @PathVariable Integer book_id, @Valid @RequestBody CreateBookUserRequest request) {
        User user = userRepository.findById(user_id).orElseThrow(() -> new NoSuchElementException("No user with id '" + user_id + "'"));
        Book book = bookRepository.findById(book_id).orElseThrow(() -> new NoSuchElementException("No book with id '" + book_id + "'"));

        BookUser bookUser = new BookUser();

        bookUser.setUser(user);
        bookUser.setBook(book);
        bookUser.setReadingStatus(request.getReadingStatus());
        bookUser.setTotalPages(request.getTotalPages());
        bookUser.setCurrentPage(request.getCurrentPage());

        BookUser newBookUser = bookUserRepository.save(bookUser);

        return ResponseEntity.status(HttpStatus.OK).body(BookUserMapper.toResponse(newBookUser));
    }

    @PutMapping("/{user_id}/books/{book_id}")
    public ResponseEntity<BookUserResponse> update(@PathVariable Integer user_id, @PathVariable Integer book_id, @Valid @RequestBody UpdateBookUserRequest request) {
        BookUserKey bookUserKey = new BookUserKey();
        bookUserKey.setUserId(user_id);
        bookUserKey.setBookId(book_id);

        BookUser bookUser = bookUserRepository.findById(bookUserKey).orElseThrow(() -> new NoSuchElementException("No book with id '" + book_id + "' present in collection of user with id '" + user_id + "'"));

        bookUser.setReadingStatus(request.getReadingStatus());
        bookUser.setTotalPages(request.getTotalPages());
        bookUser.setCurrentPage(request.getCurrentPage());

        BookUser changedBookUser = bookUserRepository.save(bookUser);

        return ResponseEntity.status(HttpStatus.OK).body(BookUserMapper.toResponse(changedBookUser));
    }

    @DeleteMapping("{user_id}/books/{book_id}")
    public ResponseEntity<Void> destroy(@PathVariable Integer user_id, @PathVariable Integer book_id) {
        BookUserKey bookUserKey = new BookUserKey();
        bookUserKey.setUserId(user_id);
        bookUserKey.setBookId(book_id);

        bookUserRepository.deleteById(bookUserKey);
        return ResponseEntity.noContent().build();
    }
}
