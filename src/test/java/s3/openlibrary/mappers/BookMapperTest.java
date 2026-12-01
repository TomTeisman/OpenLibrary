package s3.openlibrary.mappers;

import org.junit.jupiter.api.Test;
import s3.openlibrary.controllers.responses.BookResponse;
import s3.openlibrary.entities.Book;

import static org.junit.jupiter.api.Assertions.*;

class BookMapperTest {

    @Test
    void toResponse_shouldMapToBookResponse() {
        // Arrange
        Book book = new Book();
        book.setId(1);
        book.setOlid("O12345W");
        book.setTitle("The Hobbit");
        book.setDescription("The Hobbit is a book by J.R.R. Tolkien.");

        // Act
        BookResponse response = BookMapper.toResponse(book);

        // Assert
        assertEquals(1, response.id());
        assertEquals("O12345W", response.olid());
        assertEquals("The Hobbit", response.title());
        assertEquals("The Hobbit is a book by J.R.R. Tolkien.", response.description());
    }

    @Test
    void toResponse_shouldReturnNullValuesAsNull() {
        // Arrange
        Book book = new Book();
        book.setId(1);
        book.setOlid("O123245W");
        book.setTitle("The Hobbit");

        // Act
        BookResponse response = BookMapper.toResponse(book);

        // Assert
        assertEquals(1, response.id());
        assertEquals("O123245W", response.olid());
        assertEquals("The Hobbit", response.title());

        assertNull(response.description());
    }

    @Test
    void toResponse_shouldReturnEmptyValuesAsEmpty() {
        // Arrange
        Book book = new Book();
        book.setId(1);
        book.setOlid("O12345W");
        book.setTitle("The Hobbit");
        book.setDescription("");

        // Act
        BookResponse response = BookMapper.toResponse(book);

        // Assert
        assertEquals(1, response.id());
        assertEquals("O12345W", response.olid());
        assertEquals("The Hobbit", response.title());

        assertNotNull(response.description());
    }
}