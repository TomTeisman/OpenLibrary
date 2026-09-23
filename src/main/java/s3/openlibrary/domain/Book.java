package s3.openlibrary.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Book {
    @JsonProperty("title")
    private String name;

    @JsonProperty("author_name")
    private List<String> authors;

    @JsonProperty("isbn")
    private List<String> isbn;

    public Book() {
        //
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public void setAuthors(List<String> authors) {
        this.authors = authors;
    }

    public List<String> getIsbn() {
        return isbn;
    }

    public void setIsbn(List<String> isbn) {
        this.isbn = isbn;
    }
}
