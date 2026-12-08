package s3.openlibrary.mappers;

import org.junit.jupiter.api.Test;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.controllers.responses.BookUserResponse;
import s3.openlibrary.domain.ReadingStatus;
import s3.openlibrary.entities.Book;
import s3.openlibrary.entities.BookUser;
import s3.openlibrary.entities.User;
import s3.openlibrary.entities.keys.BookUserKey;

import static org.junit.jupiter.api.Assertions.*;

class BookUserMapperTest {

    @Test
    void toResponse_shouldMapToBookUserResponse() {
        // Arrange
        Book book = new Book();
        book.setId(1);
        book.setOlid("O12345W");
        book.setTitle("The Hobbit");
        book.setDescription("The Hobbit is a book written by J.R.R. Tolkien");

        User user = new User();
        user.setId(1);
        user.setName("John Doe");
        user.setEmail("j.doe@email.com");

        BookUserKey key = new BookUserKey();
        key.setBookId(1);
        key.setUserId(1);

        BookUser bookUser = new BookUser();
        bookUser.setId(key);
        bookUser.setBook(book);
        bookUser.setUser(user);
        bookUser.setReadingStatus(ReadingStatus.UNREAD);
        bookUser.setTotalPages(445);
        bookUser.setCurrentPage(65);

        // Act
        BookUserResponse response = BookUserMapper.toResponse(bookUser);

        // Assert
        assertEquals(new BookResponse(1, "O12345W", "The Hobbit", "The Hobbit is a book written by J.R.R. Tolkien"), response.book());
        assertEquals(ReadingStatus.UNREAD, response.readingStatus());
        assertEquals(445, response.totalPages());
        assertEquals(65, response.currentPage());
    }

    @Test
    void toResponse_shouldMapNullBookFields() {
        // Arrange
        Book book = new Book();
        book.setId(1);
        book.setOlid("O12345W");
        book.setTitle("The Hobbit");

        User user = new User();
        user.setId(1);
        user.setName("John Doe");
        user.setEmail("j.doe@email.com");

        BookUserKey key = new BookUserKey();
        key.setBookId(1);
        key.setUserId(1);

        BookUser bookUser = new BookUser();
        bookUser.setId(key);
        bookUser.setBook(book);
        bookUser.setUser(user);
        bookUser.setReadingStatus(ReadingStatus.READING);
        bookUser.setTotalPages(445);
        bookUser.setCurrentPage(65);

        // Act
        BookUserResponse response = BookUserMapper.toResponse(bookUser);

        // Assert
        assertEquals(new BookResponse(1, "O12345W", "The Hobbit", null), response.book());
        assertEquals(ReadingStatus.READING, response.readingStatus());
        assertEquals(445, response.totalPages());
        assertEquals(65, response.currentPage());
    }

    @Test
    void toResponse_shouldMapZeroCurrentPage() {
        // Arrange
        Book book = new Book();
        book.setId(1);
        book.setOlid("O12345W");
        book.setTitle("The Hobbit");

        User user = new User();
        user.setId(1);
        user.setName("John Doe");
        user.setEmail("j.doe@email.com");

        BookUserKey key = new BookUserKey();
        key.setBookId(1);
        key.setUserId(1);

        BookUser bookUser = new BookUser();
        bookUser.setId(key);
        bookUser.setBook(book);
        bookUser.setUser(user);
        bookUser.setReadingStatus(ReadingStatus.READ);
        bookUser.setTotalPages(445);
        bookUser.setCurrentPage(0);

        // Act
        BookUserResponse response = BookUserMapper.toResponse(bookUser);

        // Assert
        assertEquals(new BookResponse(1, "O12345W", "The Hobbit", null), response.book());
        assertEquals(ReadingStatus.READ, response.readingStatus());
        assertEquals(445, response.totalPages());
        assertEquals(0, response.currentPage());
    }
}