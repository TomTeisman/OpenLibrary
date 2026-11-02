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
    void test_getKey_returns_key() {
        Book book = new Book();
        book.setKey("/books/OL12345W");

        assertEquals("/books/OL12345W", book.getKey());
    }

    @Test
    void test_getKey_returns_null_when_not_set() {
        Book book = new Book();
        assertNull(book.getKey());
    }
}