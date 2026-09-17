package s3.openlibrary.controllers.responses;

import s3.openlibrary.domain.Book;

import java.util.List;

public class BookResponse {
    private Integer numFound;
    private List<Book> docs;

    public int getNumFound() {
        return numFound;
    }

    public void setNumFound(Integer numFound) {
        this.numFound = numFound;
    }

    public List<Book> getDocs() {
        return docs;
    }

    public void setDocs(List<Book> docs) {
        this.docs = docs;
    }
}
