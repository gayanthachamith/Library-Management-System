package sef.module09.activity;

import java.util.*;

public class Shelf {
    private final String code;

    // Map implementation: LinkedHashMap keeps insertion order (nice for printing)
    private final Map<String, Book> booksByIsbn = new LinkedHashMap<>();

    public Shelf(String code) {
        this.code = code;
    }

    public String getCode() { return code; }

    public boolean containsIsbn(String isbn) {
        return booksByIsbn.containsKey(isbn);
    }

    public void addBook(Book book) {
        booksByIsbn.put(book.getIsbn(), book);
    }

    public Book removeBook(String isbn) {
        return booksByIsbn.remove(isbn);
    }

    public Book getBook(String isbn) {
        return booksByIsbn.get(isbn);
    }

    // List usage: returning as List for iteration/printing
    public List<Book> getAllBooks() {
        return new ArrayList<>(booksByIsbn.values());
    }

    public Collection<Book> values() {
        return booksByIsbn.values();
    }
}
