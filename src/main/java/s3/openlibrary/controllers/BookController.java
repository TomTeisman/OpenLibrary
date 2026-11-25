package s3.openlibrary.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s3.openlibrary.controllers.requests.CreateBookRequest;
import s3.openlibrary.controllers.requests.UpdateBookRequest;
import s3.openlibrary.entities.Book;
import s3.openlibrary.repositories.BookRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("api/books")
public class BookController {
    BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> index() {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public Book show(@PathVariable("id") Integer id) {
        return bookRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No resource found with id '" + id + "'"));
    }

    @PostMapping
    public ResponseEntity<Book> store(@Valid @RequestBody CreateBookRequest request) {
        Book book = new Book();

        book.setOlid(request.getOlid());
        book.setTitle(request.getTitle());
        book.setDescription(request.getDescription());

        Book newBook = bookRepository.save(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable("id") Integer id, @Valid @RequestBody UpdateBookRequest newBook) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No resource found with id '" + id + "'"));

        book.setOlid(newBook.getOlid());
        book.setTitle(newBook.getTitle());
        book.setDescription(newBook.getDescription());

        Book changedBook = bookRepository.save(book);

        return ResponseEntity.status(HttpStatus.OK).body(changedBook);
    }

    @DeleteMapping("/{id}")
    public void destroy(@PathVariable("id") Integer id) {
        bookRepository.deleteById(id);
    }
}
