package s3.openlibrary.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void test_getName_returns_name() {
        Book book = new Book();
        book.setName("The Hobbit");

        assertEquals("The Hobbit", book.getName());
    }

    @Test
    void test_getName_returns_null_when_not_set() {
        Book book = new Book();

        assertNull(book.getName());
    }

    @Test
    void test_setName() {
        Book book = new Book();
        book.setName("The Hobbit");

        assertEquals("The Hobbit", book.getName());
    }

    @Test
    void test_getAuthors_returns_list_of_authors() {
        ArrayList<String> authors = new ArrayList<>();
        authors.add("J. R. R. Tolkien");
        authors.add("J. K. Rowling");
        authors.add("John Flanagan");

        Book book = new Book();
        book.setAuthors(authors);

        assertEquals(authors, book.getAuthors());
    }

    @Test
    void test_getAuthors_returns_null_when_not_set() {
        Book book = new Book();
        assertNull(book.getAuthors());
    }

    @Test
    void test_setAuthors() {
        ArrayList<String> authors = new ArrayList<>();
        authors.add("J. R. R. Tolkien");
        authors.add("J. K. Rowling");
        authors.add("John Flanagan");

        Book book = new Book();
        book.setAuthors(authors);

        assertEquals(authors, book.getAuthors());
    }

    @Test
    void getIsbn_returns_list_of_isbns() {
        ArrayList<String> isbn = new ArrayList<>();
        isbn.add("123-456-7890");
        isbn.add("456-123-9870");
        isbn.add("987-654-3210");

        Book book = new Book();
        book.setIsbn(isbn);

        assertEquals(isbn, book.getIsbn());
    }

    @Test
    void getIsbn_returns_null_when_empty() {
        Book book = new Book();
        assertNull(book.getIsbn());
    }

    @Test
    void test_setIsbn() {
        ArrayList<String> isbn = new ArrayList<>();
        isbn.add("123-456-7890");
        isbn.add("456-123-9870");
        isbn.add("987-654-3210");

        Book book = new Book();
        book.setIsbn(isbn);

        assertEquals(isbn, book.getIsbn());
    }

    @Test
    void test_fail() {
        assertTrue(false);
    }
}