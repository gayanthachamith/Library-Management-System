package sef.module09.activity;



import java.util.Objects;

public class Book {
    private final String isbn;     // unique key
    private String author;
    private String name;
    private int publishYear;        // simplified date
    private BookState state;

    // location fields (kept in book too, to display easily)
    private String sectionName;
    private String shelfCode;

    public Book(String isbn, String author, String name, int publishYear, BookState state) {
        if (!isValidIsbn(isbn)) {
            throw new IllegalArgumentException("Invalid ISBN format. Use 10 or 13 digits (hyphens allowed).");
        }
        this.isbn = normalizeIsbn(isbn);
        this.author = author;
        this.name = name;
        this.publishYear = publishYear;
        this.state = state;
    }

    // Simple ISBN validation (10 or 13 digits, hyphens allowed)
    public static boolean isValidIsbn(String isbn) {
        if (isbn == null) return false;
        String digits = isbn.replace("-", "").trim();
        return digits.matches("\\d{10}") || digits.matches("\\d{13}");
    }

    public static String normalizeIsbn(String isbn) {
        return isbn.replace("-", "").trim();
    }

    public String getIsbn() { return isbn; }
    public String getAuthor() { return author; }
    public String getName() { return name; }
    public int getPublishYear() { return publishYear; }
    public BookState getState() { return state; }
    public String getSectionName() { return sectionName; }
    public String getShelfCode() { return shelfCode; }

    public void setAuthor(String author) { this.author = author; }
    public void setName(String name) { this.name = name; }
    public void setPublishYear(int publishYear) { this.publishYear = publishYear; }
    public void setState(BookState state) { this.state = state; }

    public void setLocation(String sectionName, String shelfCode) {
        this.sectionName = sectionName;
        this.shelfCode = shelfCode;
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", author='" + author + '\'' +
                ", name='" + name + '\'' +
                ", publishYear=" + publishYear +
                ", state=" + state +
                ", section='" + sectionName + '\'' +
                ", shelf='" + shelfCode + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}
